-- ============================================================================
-- DOT-HERE (Versión 3.0 Final) - Script Completo de Base de Datos
-- Motor: SQLite 3 (integrado en Android mediante Room ORM 2.6.1, DB version = 3)
-- Archivo físico en dispositivo: /data/data/com.crochet.app/databases/dot_here_inventory.db
-- ============================================================================

PRAGMA foreign_keys = ON;
PRAGMA user_version = 3;

-- ============================================================================
-- 1. CREACIÓN DE TABLAS, RELACIONES, ÍNDICES Y RESTRICCIONES
-- ============================================================================

CREATE TABLE IF NOT EXISTS `materials` (
    `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
    `name` TEXT NOT NULL,
    `quantity` REAL NOT NULL CHECK (`quantity` >= 0),
    `unit` TEXT NOT NULL,
    `imagePath` TEXT,
    `notes` TEXT NOT NULL DEFAULT '',
    `createdAt` INTEGER NOT NULL
);

CREATE TABLE IF NOT EXISTS `tags` (
    `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
    `name` TEXT NOT NULL,
    `colorHex` TEXT NOT NULL
);

CREATE TABLE IF NOT EXISTS `material_tag_cross_ref` (
    `materialId` INTEGER NOT NULL,
    `tagId` INTEGER NOT NULL,
    PRIMARY KEY(`materialId`, `tagId`),
    FOREIGN KEY(`materialId`) REFERENCES `materials`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE,
    FOREIGN KEY(`tagId`) REFERENCES `tags`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE
);
CREATE INDEX IF NOT EXISTS `index_material_tag_cross_ref_tagId`
    ON `material_tag_cross_ref` (`tagId`);

CREATE TABLE IF NOT EXISTS `products` (
    `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
    `name` TEXT NOT NULL,
    `description` TEXT,
    `price` REAL NOT NULL DEFAULT 0.0 CHECK (`price` >= 0),
    `dimensions` TEXT,
    `frontImagePath` TEXT,
    `backImagePath` TEXT,
    `leftImagePath` TEXT,
    `rightImagePath` TEXT,
    `topImagePath` TEXT,
    `bottomImagePath` TEXT,
    `createdAt` INTEGER NOT NULL
);

CREATE TABLE IF NOT EXISTS `product_material_cross_ref` (
    `productId` INTEGER NOT NULL,
    `materialId` INTEGER NOT NULL,
    PRIMARY KEY(`productId`, `materialId`),
    FOREIGN KEY(`productId`) REFERENCES `products`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE,
    FOREIGN KEY(`materialId`) REFERENCES `materials`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE
);
CREATE INDEX IF NOT EXISTS `index_product_material_cross_ref_materialId`
    ON `product_material_cross_ref` (`materialId`);

CREATE TABLE IF NOT EXISTS `product_tag_cross_ref` (
    `productId` INTEGER NOT NULL,
    `tagId` INTEGER NOT NULL,
    PRIMARY KEY(`productId`, `tagId`),
    FOREIGN KEY(`productId`) REFERENCES `products`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE,
    FOREIGN KEY(`tagId`) REFERENCES `tags`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE
);
CREATE INDEX IF NOT EXISTS `index_product_tag_cross_ref_tagId`
    ON `product_tag_cross_ref` (`tagId`);

CREATE TABLE IF NOT EXISTS `spectral_signatures` (
    `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
    `modelName` TEXT NOT NULL,
    `stitchType` TEXT NOT NULL,
    `hookSizeMm` REAL NOT NULL CHECK (`hookSizeMm` > 0),
    `dominantFreqX` REAL NOT NULL,
    `dominantFreqY` REAL NOT NULL,
    `yarnMetersPerStitch` REAL NOT NULL DEFAULT 0.035 CHECK (`yarnMetersPerStitch` > 0),
    `referenceImagePath` TEXT NOT NULL,
    `createdAt` INTEGER NOT NULL
);

-- ============================================================================
-- 2. VISTAS, PROCEDIMIENTOS Y DISPARADORES
-- ============================================================================

CREATE VIEW IF NOT EXISTS `vw_product_material_summary` AS
SELECT
    p.id AS product_id,
    p.name AS product_name,
    p.price,
    COUNT(pm.materialId) AS linked_materials_count
FROM products p
LEFT JOIN product_material_cross_ref pm ON p.id = pm.productId
GROUP BY p.id;

-- ============================================================================
-- 3. DATOS INICIALES Y DATOS DE PRUEBA (SIN INFORMACIÓN PERSONAL REAL)
-- ============================================================================

INSERT INTO `tags` (`id`, `name`, `colorHex`) VALUES
    (1, 'Algodón 4/2', '#C85A32'),
    (2, 'Acrílico Medio', '#2E7D32'),
    (3, 'Aguja 3.0 mm', '#0277BD'),
    (4, 'Amigurumi', '#5E35B1');

INSERT INTO `materials` (`id`, `name`, `quantity`, `unit`, `imagePath`, `notes`, `createdAt`) VALUES
    (1, 'Hilo Algodón Beige', 12.0, 'ovillos', NULL, 'Calibre medio para prendas planas', 1734000000000),
    (2, 'Lana Acrílica Terracota', 8.5, 'ovillos', NULL, 'Lote estándar de prueba', 1734000100000),
    (3, 'Aguja Ergonómica 3.0 mm', 4.0, 'unidades', NULL, 'Punta de aluminio', 1734000200000),
    (4, 'Hilo Algodón Azul Cielo', 6.0, 'ovillos', NULL, 'Para muestra esférica', 1734000250000);

INSERT INTO `material_tag_cross_ref` (`materialId`, `tagId`) VALUES
    (1, 1),
    (2, 2),
    (3, 3),
    (4, 1),
    (4, 4);

INSERT INTO `products` (`id`, `name`, `description`, `price`, `dimensions`, `createdAt`) VALUES
    (1, 'Muestra Cuadrada Punto Bajo', 'Tejido plano regular de prueba 20x20 cm', 25000.0, '20x20 cm', 1734000300000),
    (2, 'Bolso Tejido Terracota', 'Bolso rectangular en medio punto alto', 65000.0, '28x22x8 cm', 1734000350000);

INSERT INTO `product_material_cross_ref` (`productId`, `materialId`) VALUES
    (1, 1),
    (1, 3),
    (2, 2),
    (2, 3);

INSERT INTO `product_tag_cross_ref` (`productId`, `tagId`) VALUES
    (1, 1),
    (2, 2);

INSERT INTO `spectral_signatures` (
    `id`, `modelName`, `stitchType`, `hookSizeMm`, `dominantFreqX`, `dominantFreqY`,
    `yarnMetersPerStitch`, `referenceImagePath`, `createdAt`
) VALUES
    (1, 'Muestra Base Punto Bajo', 'Punto Bajo', 3.0, 0.0586, 0.0547, 0.028, 'filesDir/vision/sample_pb.jpg', 1734000400000),
    (2, 'Muestra Base Medio Punto', 'Medio Punto', 3.5, 0.0508, 0.0469, 0.035, 'filesDir/vision/sample_mpa.jpg', 1734000450000);

-- ============================================================================
-- 4. INSTRUCCIONES DE RESPALDO Y RESTAURACIÓN
-- ============================================================================
-- RESPALDO:
--   adb exec-out run-as com.crochet.app cat databases/dot_here_inventory.db > backup_dot_here.db
--   sqlite3 dot_here_inventory.db ".backup 'backup_dot_here.db'"
--
-- RESTAURACIÓN:
--   adb push backup_dot_here.db /data/local/tmp/backup_dot_here.db
--   adb shell "run-as com.crochet.app cp /data/local/tmp/backup_dot_here.db databases/dot_here_inventory.db"
--   sqlite3 dot_here_inventory.db < dot_here_database_v3.sql
-- ============================================================================
