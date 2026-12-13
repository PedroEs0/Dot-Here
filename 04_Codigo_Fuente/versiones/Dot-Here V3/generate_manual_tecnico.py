# -*- coding: utf-8 -*-
from docx_builder import DocxBuilder

doc = DocxBuilder()

# ==========================================
# PORTADA DEL MANUAL TÉCNICO
# ==========================================
doc.add_title("DOT-HERE")
doc.add_subtitle("Aplicación móvil con visión artificial para el control de insumos y puntos en tejidos de crochet en Cúcuta, 2026", bold=True)
doc.add_paragraph("", justify=False)
doc.add_subtitle("Manual Técnico", bold=True)
doc.add_subtitle("Versión 3.0 (Final)", bold=True)
doc.add_paragraph("", justify=False)
doc.add_subtitle("Autores:", bold=True)
doc.add_subtitle("Pedro José Esquea Osorio", bold=False)
doc.add_subtitle("Kevin Julian Angarita Vega", bold=False)
doc.add_paragraph("", justify=False)
doc.add_subtitle("Director: Harvey Michael Gamboa Peña", bold=False)
doc.add_paragraph("", justify=False)
doc.add_subtitle("Universidad de Pamplona — Facultad de Ingenierías y Arquitectura", bold=False)
doc.add_subtitle("Programa de Ingeniería de Sistemas", bold=False)
doc.add_subtitle("2026", bold=False)

doc.add_page_break()

# ==========================================
# FICHA DE CONTROL E HISTORIA DE REVISIONES
# ==========================================
doc.add_table(
    "Ficha de Control del Documento",
    ["DOCUMENTO", "VERSIÓN", "FECHA"],
    [
        ["Dot-Here — Manual Técnico del Sistema", "3.0 (Final)", "12/12/2026"]
    ],
    [4500, 1800, 2200]
)

doc.add_heading_2("Historia de Revisiones")
doc.add_table(
    "Registro de Versiones",
    ["FECHA", "VERSIÓN", "DESCRIPCIÓN", "AUTOR"],
    [
        ["12/12/2026", "3.0", "Manual técnico completo de la versión final (Insumos, Productos 6 Caras, Visión Artificial FFT 2D y Patrones de Construcción).", "Pedro Esquea / Kevin Angarita"]
    ],
    [1300, 1000, 4000, 2200]
)

doc.add_page_break()

# ==========================================
# TABLA DE CONTENIDOS
# ==========================================
doc.add_heading_1("Tabla de Contenidos")
doc.add_paragraph("1. Introducción")
doc.add_paragraph("2. Requisitos")
doc.add_paragraph("3. Arquitectura")
doc.add_paragraph("4. Diseño")
doc.add_paragraph("5. Base de Datos")
doc.add_paragraph("6. Código")
doc.add_paragraph("7. API e Integraciones")
doc.add_paragraph("8. Instalación y Despliegue")
doc.add_paragraph("9. Seguridad")
doc.add_paragraph("10. Pruebas")
doc.add_paragraph("11. Mantenimiento")
doc.add_paragraph("12. Limitaciones")

doc.add_page_break()

# ==========================================
# 1. INTRODUCCIÓN
# ==========================================
doc.add_heading_1("Manual Técnico del Sistema")

doc.add_heading_2("1. Introducción")
doc.add_paragraph("Propósito: Este manual técnico documenta de forma integral la arquitectura, diseño, modelo de datos, código fuente, seguridad, pruebas y mantenimiento de la aplicación móvil Dot-Here, sirviendo como guía de referencia para desarrolladores y evaluadores.")
doc.add_paragraph("Alcance: Cubre la totalidad del sistema desarrollado en Kotlin para Android bajo el paquete com.crochet.app, operando 100 % offline (Edge Computing) para la gestión de inventario de insumos, catalogación de productos de 6 caras con trazabilidad y conteo de puntos mediante Transformada Rápida de Fourier 2D (FFT 2D) con generación de patrones de construcción.")
doc.add_paragraph("Versión: 3.0 (Final) — Diciembre de 2026.")

# ==========================================
# 2. REQUISITOS
# ==========================================
doc.add_heading_2("2. Requisitos")
doc.add_table(
    "Tabla 1. Requisitos de Hardware, Sistema Operativo, Lenguajes y Frameworks",
    ["COMPONENTE", "ESPECIFICACIÓN", "VERSIÓN"],
    [
        ["Hardware Dispositivo", "Teléfono Android gama media (>= 3 GB RAM, cámara trasera >= 8 MP, >= 200 MB libres)", "ARM64 / x86_64"],
        ["Sistema Operativo", "Android 7.0 Nougat o superior (targetSdk 34)", "API 24 - 34"],
        ["Lenguaje", "Kotlin + Coroutines (Dispatchers.Default / Dispatchers.IO)", "1.9.23"],
        ["UI Framework", "Jetpack Compose + Material Design 3 + Navigation Compose", "BOM 2024.05.00"],
        ["Persistencia", "Room ORM sobre SQLite local", "2.6.1 (DB v3)"],
        ["Inyección de Dependencias", "Dagger Hilt + KSP", "2.51.1"],
        ["Cámara e Imágenes", "CameraX + Coil Compose", "1.3.3 / 2.6.0"],
        ["Procesamiento Matemático", "JTransforms (DoubleFFT_2D) — FFT 2D puro en JVM", "3.1"]
    ],
    [2200, 4500, 1800]
)

# ==========================================
# 3. ARQUITECTURA
# ==========================================
doc.add_heading_2("3. Arquitectura")
doc.add_paragraph("El sistema implementa Clean Architecture combinada con el patrón MVVM (Model-View-ViewModel) y flujo unidireccional de datos (UDF). Se divide en tres capas desacopladas:")
doc.add_bullet("Capa de Presentación (UI): Jetpack Compose, StateFlow y ViewModels (InventoryViewModel, ProductViewModel, VisionViewModel).")
doc.add_bullet("Capa de Dominio (Domain): Modelos puros (Material, Product, Tag), contratos de repositorio y el motor determinista de visión (PerspectiveCorrector, ImagePreprocessor, Fft2DProcessor, PeakDetector, YarnConsumptionEstimator, CrochetPatternGenerator).")
doc.add_bullet("Capa de Datos (Data): Room SQLite, DAOs, FileStorageHelper para almacenamiento interno en filesDir y repositorios Singleton.")
doc.add_paragraph("Justificación de tecnologías: Se eligió Kotlin + Jetpack Compose por su rendimiento nativo y UI reactiva; Room por su verificación de consultas SQL en compilación; y JTransforms (FFT 2D) en lugar de redes neuronales pesadas (YOLO/ViT) por su complejidad O(N log N) y ejecución 100 % offline en teléfonos de gama media sin GPU.")

doc.add_figure_marker(
    "1",
    "Diagrama de Componentes y Despliegue de Dot-Here",
    [
        "[MARCADOR DE DIAGRAMA DE ARQUITECTURA]",
        "Dispositivo Android: Compose UI -> ViewModels -> Dominio (Motor FFT 2D) -> Room SQLite + filesDir"
    ],
    caption="Arquitectura de componentes y despliegue local 100 % offline."
)

# ==========================================
# 4. DISEÑO
# ==========================================
doc.add_heading_2("4. Diseño")
doc.add_paragraph("Historias de Usuario principales del sistema:")
doc.add_bullet("HU-01 (Insumos): Como artesano, quiero registrar hilos, agujas y accesorios con foto y etiquetas de color para controlar el stock del taller.")
doc.add_bullet("HU-02 (Productos): Como artesano, quiero capturar hasta 6 caras de una pieza terminada y vincular los insumos usados para mantener trazabilidad.")
doc.add_bullet("HU-03 (Conteo IA): Como artesano, quiero fotografiar un tejido plano o elegir un producto guardado, delimitar sus 4 esquinas y obtener puntos, vueltas, hilo estimado y patrón de construcción.")

doc.add_figure_marker(
    "2",
    "Diagrama de Secuencia del Análisis Espectral (FFT 2D)",
    [
        "[MARCADOR DE DIAGRAMA DE SECUENCIA]",
        "Usuario -> StitchCaptureScreen -> VisionViewModel (Dispatchers.Default) -> PerspectiveCorrector ->",
        "ImagePreprocessor -> Fft2DProcessor -> PeakDetector -> YarnConsumptionEstimator -> StitchAnalysisResultScreen"
    ],
    caption="Secuencia de procesamiento digital de imágenes y generación de patrón."
)

# ==========================================
# 5. BASE DE DATOS
# ==========================================
doc.add_heading_2("5. Base de Datos")
doc.add_paragraph("Motor: SQLite local administrado por Room (archivo dot_here_inventory.db, versión 3). Las imágenes no se guardan como BLOB sino como rutas String hacia almacenamiento interno privado.")

doc.add_table(
    "Tabla 2. Diccionario de Datos — Entidades de Room",
    ["TABLA", "CAMPOS PRINCIPALES", "DESCRIPCIÓN"],
    [
        ["materials", "id (PK), name, quantity, unit, imagePath, notes, createdAt", "Inventario de hilos, agujas y accesorios."],
        ["tags", "id (PK), name, colorHex", "Etiquetas clasificatorias con color HEX."],
        ["material_tag_cross_ref", "materialId (FK), tagId (FK)", "Relación N:M entre materiales y etiquetas."],
        ["products", "id (PK), name, description, price, dimensions, front..bottomImagePath, createdAt", "Productos tejidos con hasta 6 vistas."],
        ["product_material_cross_ref", "productId (FK), materialId (FK)", "Trazabilidad N:M entre productos e insumos."],
        ["product_tag_cross_ref", "productId (FK), tagId (FK)", "Relación N:M entre productos y etiquetas."],
        ["spectral_signatures", "id (PK), modelName, stitchType, hookSizeMm, dominantFreqX, dominantFreqY, yarnMetersPerStitch, referenceImagePath, createdAt", "Firmas espectrales calibradas manualmente."]
    ],
    [2200, 3500, 2800]
)

# ==========================================
# 6. CÓDIGO
# ==========================================
doc.add_heading_2("6. Código")
doc.add_paragraph("Estructura de carpetas bajo app/src/main/java/com/crochet/app/:")
doc.add_bullet("data/local/ (AppDatabase.kt, dao/, entity/, relation/) y data/repository/ (InventoryRepositoryImpl, ProductRepositoryImpl, VisionRepositoryImpl).")
doc.add_bullet("domain/model/, domain/repository/ y domain/vision/ (PerspectiveCorrector, ImagePreprocessor, Fft2DProcessor, PeakDetector, YarnConsumptionEstimator, CrochetPatternGenerator).")
doc.add_bullet("di/ (AppModule.kt para Hilt) y util/ (FileStorageHelper.kt para compresión JPEG 80 % y reciclaje de Bitmaps).")
doc.add_bullet("ui/ (inventory/, products/, vision/, tags/, navigation/, theme/).")
doc.add_paragraph("Convenciones: Código en Kotlin idiomático, nomenclatura PascalCase para clases/composables y camelCase para funciones/propiedades, comentarios KDoc en español.")

# ==========================================
# 7. API E INTEGRACIONES
# ==========================================
doc.add_heading_2("7. API e Integraciones")
doc.add_paragraph("Dot-Here es 100 % offline: no consume APIs REST ni servicios en la nube, por lo que no requiere tokens ni autenticación remota. Las integraciones internas se realizan mediante rutas de Navigation Compose en NavGraph.kt y FileProvider para captura segura con CameraX:")
doc.add_table(
    "Tabla 3. Rutas de Navegación Interna (NavGraph)",
    ["RUTA", "PARÁMETROS", "RESPUESTA / DESTINO"],
    [
        ["main_dashboard", "Ninguno", "Contenedor con 3 pestañas: Insumos, Productos, Contar (IA)."],
        ["material_form?materialId={id}", "materialId: Long (opcional)", "Crea o edita un insumo en Room."],
        ["material_detail/{materialId}", "materialId: Long", "Detalle del insumo y productos vinculados."],
        ["product_form?productId={id}", "productId: Long (opcional)", "Crea/edita producto y vincula insumos."],
        ["product_detail_3d/{productId}", "productId: Long", "Carrusel 2D de 6 caras y acceso directo a Contar (IA)."],
        ["guided_capture/{productId}", "productId: Long", "Asistente CameraX para las 6 caras."],
        ["stitch_capture?imagePath={path}", "imagePath: String (opcional)", "Lienzo de 4 esquinas para análisis FFT 2D."],
        ["stitch_analysis_result", "Estado compartido en VisionRepository", "Espectro FFT, conteo, calibración y patrón de construcción."]
    ],
    [2500, 2200, 3800]
)

# ==========================================
# 8. INSTALACIÓN Y DESPLIEGUE
# ==========================================
doc.add_heading_2("8. Instalación y Despliegue")
doc.add_paragraph("Variables de entorno requeridas: ANDROID_HOME (Android SDK 34) y JAVA_HOME (JDK 17 o 21). No se requieren llaves API ni secretos externos.")
doc.add_code_block("""# Clonar el repositorio (habilitando rutas largas en Windows)
git clone -c core.longpaths=true https://github.com/PedroEs0/Dot-Here.git

# Compilar APK de depuración desde la carpeta del proyecto
./gradlew assembleDebug

# Instalar en dispositivo físico conectado por USB
adb install app/build/outputs/apk/debug/app-debug.apk""")

# ==========================================
# 9. SEGURIDAD
# ==========================================
doc.add_heading_2("9. Seguridad")
doc.add_bullet("Roles y contraseñas: Al ser una aplicación monousuario local offline, no almacena contraseñas ni credenciales.")
doc.add_bullet("Permisos: Únicamente android.permission.CAMERA solicitado en tiempo de ejecución para captura fotográfica.")
doc.add_bullet("Protección de datos personales: Todas las fotos y registros SQLite residen en el almacenamiento interno privado de la app (context.filesDir), inaccesible para otras aplicaciones y sin transmisión externa, cumpliendo la Ley 1581 de 2012.")

# ==========================================
# 10. PRUEBAS
# ==========================================
doc.add_heading_2("10. Pruebas")
doc.add_paragraph("Ejecución de pruebas de compilación y verificación en dispositivo físico:")
doc.add_bullet("Compilación y análisis estático: Ejecutar './gradlew compileDebugKotlin assembleDebug' (resultado: BUILD SUCCESSFUL, 0 errores).")
doc.add_bullet("Pruebas funcionales en dispositivo real: Verificación de captura CameraX con permisos en tiempo de ejecución, persistencia en Room tras reinicio de la app, trazabilidad bidireccional Insumo-Producto y análisis FFT 2D con tiempos menores a 1.5 segundos en gama media.")

# ==========================================
# 11. MANTENIMIENTO
# ==========================================
doc.add_heading_2("11. Mantenimiento")
doc.add_bullet("Respaldo y restauración: Los datos residen en /data/data/com.crochet.app/databases/dot_here_inventory.db y filesDir/. Un respaldo requiere exportar la base de datos y las subcarpetas de imágenes.")
doc.add_bullet("Registros (Logs): Errores de cámara o decodificación se registran en Logcat de Android Studio.")
doc.add_bullet("Fallas frecuentes y solución: Si la cámara no abre, verificar permiso CAMERA en Ajustes. Si ocurre lentitud en dispositivos antiguos, FileStorageHelper limita automáticamente las imágenes a 1024 px (JPEG 80 %) y recicla Bitmaps.")

# ==========================================
# 12. LIMITACIONES
# ==========================================
doc.add_heading_2("12. Limitaciones")
doc.add_bullet("Alcance geométrico del algoritmo FFT 2D: Diseñado para tejidos planos de patrón regular; patrones muy calados o superficies con curvatura pronunciada (amigurumis) presentan mayor margen de error.")
doc.add_bullet("Dependencia de iluminación: Sombras muy marcadas o fotos desenfocadas pueden atenuar los picos espectrales.")
doc.add_bullet("Mejoras futuras: Exportación de inventario/patrones a PDF, respaldo automático cifrado en la nube opcional y clasificación automática de tipo de punto.")

output_docx = "C:/Users/Pedro Esquea/.gemini/antigravity/scratch/crochet-app/Manual_Tecnico_Dot_Here_V3.docx"
doc.save(output_docx)
print("Manual Tecnico actualizado en:", output_docx)
