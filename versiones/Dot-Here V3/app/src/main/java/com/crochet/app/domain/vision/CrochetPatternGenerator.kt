package com.crochet.app.domain.vision

import javax.inject.Inject
import javax.inject.Singleton

enum class PatternStructureType(val label: String) {
    FLAT("Tejido Plano"),
    CIRCULAR("Circular / Anillo Mágico")
}

data class GeneratedCrochetPattern(
    val title: String,
    val structureType: PatternStructureType,
    val lines: List<String>,
    val closingNote: String
) {
    fun toPlainText(): String = buildString {
        appendLine(title)
        appendLine()
        lines.forEach { appendLine(it) }
        appendLine(closingNote)
    }
}

/**
 * Generador automático de patrones de construcción en crochet (V3)
 * a partir del conteo espectral (puntos, vueltas y tipo de punto).
 */
@Singleton
class CrochetPatternGenerator @Inject constructor() {

    fun generate(
        stitchesPerRow: Int,
        rows: Int,
        stitchType: String,
        structureType: PatternStructureType
    ): GeneratedCrochetPattern {
        val safeStitches = stitchesPerRow.coerceAtLeast(6)
        val safeRows = rows.coerceAtLeast(1)
        val abbr = stitchAbbreviation(stitchType)
        val turningChains = turningChainsFor(stitchType)

        return when (structureType) {
            PatternStructureType.FLAT -> buildFlatPattern(
                stitches = safeStitches,
                rows = safeRows,
                stitchType = stitchType,
                abbr = abbr,
                turningChains = turningChains
            )
            PatternStructureType.CIRCULAR -> buildCircularPattern(
                targetStitches = safeStitches,
                totalRows = safeRows,
                stitchType = stitchType,
                abbr = abbr
            )
        }
    }

    private fun buildFlatPattern(
        stitches: Int,
        rows: Int,
        stitchType: String,
        abbr: String,
        turningChains: Int
    ): GeneratedCrochetPattern {
        val totalBaseChains = stitches + turningChains
        val lines = mutableListOf<String>()
        lines.add("0. Base: $totalBaseChains cad ($stitches + $turningChains cad de subida);")
        if (rows == 1) {
            lines.add("1. $stitches $abbr ($stitches);")
        } else {
            lines.add("1. - $rows. $rows vueltas de $stitches $abbr ($stitches);")
        }
        lines.add("Total estimado: ${stitches * rows} puntos en $stitchType.")

        return GeneratedCrochetPattern(
            title = "Patrón Plano — $stitchType ($stitches × $rows)",
            structureType = PatternStructureType.FLAT,
            lines = lines,
            closingNote = "- Cortar la hebra, asegurar el último punto y esconder los extremos."
        )
    }

    private fun buildCircularPattern(
        targetStitches: Int,
        totalRows: Int,
        stitchType: String,
        abbr: String
    ): GeneratedCrochetPattern {
        val lines = mutableListOf<String>()
        // Múltiplo de 6 más cercano al ancho detectado (mínimo 12 para tener al menos 1 aumento)
        val maxFactor = (targetStitches / 6).coerceIn(2, 14)
        val peakStitches = maxFactor * 6

        var round = 1
        // Vuelta 1: Anillo Mágico
        lines.add("$round. 6 $abbr en AM (6);")
        round++

        // Vueltas de aumento: 2..maxFactor
        if (maxFactor >= 2) {
            lines.add("$round. 6 AUM (12);")
            round++
        }
        for (k in 1..(maxFactor - 2)) {
            val count = (k + 2) * 6
            val prefix = if (k == 1) "$abbr" else "$k $abbr"
            lines.add("$round. ($prefix, AUM)*6 ($count);")
            round++
        }

        // Vueltas rectas intermedias (al menos 1 vuelta recta o proporcional al total detectado)
        val straightRounds = (totalRows - (maxFactor * 2 - 1)).coerceAtLeast(1)
        if (straightRounds == 1) {
            lines.add("$round. $peakStitches $abbr ($peakStitches);")
            round++
        } else {
            val endStraight = round + straightRounds - 1
            lines.add("$round. - $endStraight. $straightRounds vueltas de $peakStitches $abbr ($peakStitches);")
            round = endStraight + 1
        }

        // Vueltas de disminución simétricas
        for (k in (maxFactor - 2) downTo 1) {
            val count = (k + 1) * 6
            val prefix = if (k == 1) "$abbr" else "$k $abbr"
            lines.add("$round. ($prefix, DISM)*6 ($count);")
            round++
        }
        lines.add("$round. 6 DISM;")

        return GeneratedCrochetPattern(
            title = "Patrón Circular — $stitchType ($peakStitches pts máx.)",
            structureType = PatternStructureType.CIRCULAR,
            lines = lines,
            closingNote = "- Cerrar el orificio, fijar la hebra y esconder el extremo por dentro."
        )
    }

    private fun stitchAbbreviation(stitchType: String): String {
        return when {
            stitchType.contains("Bajo", ignoreCase = true) -> "PB"
            stitchType.contains("Medio", ignoreCase = true) -> "MPA"
            stitchType.contains("Alto", ignoreCase = true) -> "PA"
            stitchType.contains("Doble", ignoreCase = true) -> "VD"
            else -> "PB"
        }
    }

    private fun turningChainsFor(stitchType: String): Int {
        return when {
            stitchType.contains("Bajo", ignoreCase = true) -> 1
            stitchType.contains("Medio", ignoreCase = true) -> 2
            stitchType.contains("Alto", ignoreCase = true) -> 3
            stitchType.contains("Doble", ignoreCase = true) -> 4
            else -> 1
        }
    }
}
