# -*- coding: utf-8 -*-
from docx_builder import DocxBuilder

doc = DocxBuilder()

# ==========================================
# PORTADA DEL MANUAL DE USUARIO
# ==========================================
doc.add_title("DOT-HERE")
doc.add_subtitle("Aplicación móvil con visión artificial para el control de insumos y puntos en tejidos de crochet en Cúcuta, 2026", bold=True)
doc.add_paragraph("", justify=False)
doc.add_subtitle("Manual de Usuario", bold=True)
doc.add_subtitle("Versión 3.0", bold=True)
doc.add_paragraph("", justify=False)
doc.add_subtitle("Autores:", bold=True)
doc.add_subtitle("Pedro José Esquea Osorio", bold=False)
doc.add_subtitle("Kevin Julian Angarita Vega", bold=False)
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
        ["Dot-Here — Manual de Apoyo al Usuario Final", "3.0 (Final)", "11/12/2026"]
    ],
    [4500, 1800, 2200]
)

doc.add_heading_2("Historia de Revisiones")
doc.add_table(
    "Registro de Versiones",
    ["FECHA", "VERSIÓN", "DESCRIPCIÓN", "AUTOR"],
    [
        ["11/12/2026", "3.0", "Versión final de Dot-Here: Conteo de puntos por FFT 2D, patrón de construcción, calibración manual, gestión de insumos, catálogo de productos y herramienta de validación.", "Pedro Esquea / Kevin Angarita"]
    ],
    [1300, 1000, 4000, 2200]
)

doc.add_page_break()

# ==========================================
# TABLA DE CONTENIDOS
# ==========================================
doc.add_heading_1("Tabla de Contenidos")
doc.add_paragraph("1. Introducción")
doc.add_paragraph("  1.1 Propósito")
doc.add_paragraph("  1.2 Alcance")
doc.add_paragraph("2. Manual de Usuario")
doc.add_paragraph("  2.1 Ingreso al Software")
doc.add_paragraph("  2.2 Navegación de los Menús y Pestañas")
doc.add_paragraph("  2.3 Navegación por medio de Iconos")
doc.add_paragraph("  2.4 Uso de los Botones de Proceso")
doc.add_paragraph("  2.5 Módulo de Insumos y Etiquetas")
doc.add_paragraph("  2.6 Módulo de Productos (6 Caras y Trazabilidad)")
doc.add_paragraph("  2.7 Módulo de Conteo de Puntos con IA (FFT 2D) y Patrón de Construcción")
doc.add_paragraph("3. Preguntas Frecuentes y Buenas Prácticas")

doc.add_page_break()

# ==========================================
# 1. INTRODUCCIÓN
# ==========================================
doc.add_heading_1("Manual de Apoyo al Usuario Final")

doc.add_heading_2("1. Introducción")

doc.add_heading_3("1.1 Propósito")
doc.add_paragraph("El propósito del presente documento es presentar al usuario final (artesanos, tejedores y propietarios de talleres de crochet en Cúcuta y Villa del Rosario) una guía detallada y práctica para el uso de la aplicación móvil Dot-Here, abarcando su instalación, navegación por pestañas, simbología de iconos, gestión de insumos, catalogación de productos y conteo automático de puntos mediante visión artificial offline.")

doc.add_heading_3("1.2 Alcance")
doc.add_paragraph("Este manual de apoyo al usuario final se centra en brindar una vista clara de todas las pantallas de Dot-Here, de tal forma que el artesano pueda familiarizarse rápidamente con el uso de las interfaces, botones de proceso, captura fotográfica guiada y herramientas de análisis espectral sin requerir conocimientos técnicos previos ni conexión a internet.")

# ==========================================
# 2. MANUAL DE USUARIO
# ==========================================
doc.add_heading_2("2. Manual de Usuario")

doc.add_heading_3("2.1 Ingreso al Software")
doc.add_paragraph("A continuación, se describe la forma como se debe acceder a la aplicación móvil Dot-Here:")
doc.add_numbered_item("1", "Ubica el icono naranja oficial de Dot-Here en el cajón de aplicaciones o pantalla principal de tu teléfono Android.")
doc.add_numbered_item("2", "Toca el icono para abrir la aplicación. No se requiere usuario, contraseña ni conexión a internet, ya que toda la información se guarda de forma segura y privada en tu propio dispositivo.")
doc.add_numbered_item("3", "Si es la primera vez que utilizas funciones de cámara, el sistema solicitará permiso de acceso a la Cámara. Pulsa 'Mientras la app está en uso' para habilitar la captura de fotos.")
doc.add_numbered_item("4", "Al ingresar, encontrarás la pantalla principal organizada en tres pestañas inferiores: Insumos, Productos y Contar (IA).")

doc.add_figure_marker(
    "1",
    "Pantalla principal de ingreso a Dot-Here",
    [
        "[MARCADOR DE CAPTURA DE PANTALLA]",
        "Pantalla de inicio de Dot-Here mostrando la barra superior naranja (#C85A32),",
        "el listado de Insumos con buscador y las 4 pestañas de navegación inferior."
    ],
    caption="Pantalla principal de Dot-Here al iniciar la aplicación."
)

doc.add_heading_3("2.2 Navegación de los Menús y Pestañas")
doc.add_paragraph("La navegación dentro de Dot-Here se realiza mediante cuatro grandes secciones ubicadas en la barra inferior de la pantalla, las cuales agrupan todas las funcionalidades del taller:")

doc.add_table(
    "Tabla 1. Descripción de Menús y Funcionalidades de Dot-Here",
    ["ICONO / SECCIÓN", "TIPO", "DESCRIPCIÓN"],
    [
        ["Insumos", "Pestaña Principal", "Permite gestionar el inventario de lanas, hilos, agujas y accesorios. Incluye buscador en tiempo real, filtro por etiquetas de color y control de existencias."],
        ["Productos", "Pestaña Principal", "Administra el catálogo de piezas tejidas terminadas. Permite registrar fotos de las 6 caras ortogonales, precio, dimensiones y vincular los insumos utilizados."],
        ["Contar (IA)", "Pestaña Principal", "Módulo de visión artificial offline (FFT 2D) para contar puntos por vuelta, vueltas totales, estimar metros de hilo y generar el patrón de construcción."],
        ["Etiquetas", "Menú Superior", "Botón ubicado en la barra superior de Insumos y Productos para crear o eliminar etiquetas personalizadas con nombre y color hexadecimal."],
        ["Patrón de Construcción", "Sección de Resultado", "Genera automáticamente las instrucciones paso a paso (modo Circular / Anillo Mágico o Tejido Plano) listas para copiar al portapapeles."]
    ],
    [1800, 1700, 5000]
)

doc.add_heading_3("2.3 Navegación por medio de Iconos")
doc.add_paragraph("La navegación en Dot-Here se realiza tocando directamente los iconos descriptivos en la barra superior, barra inferior o dentro de cada tarjeta. Los iconos principales de navegación son:")

doc.add_table(
    "Tabla 2. Iconos de Navegación",
    ["ICONO", "TIPO", "DESCRIPCIÓN"],
    [
        ["Flecha Atrás (←)", "Navegación", "Permite regresar a la pantalla inmediatamente anterior sin guardar cambios no confirmados."],
        ["Etiqueta (Label)", "Navegación", "Abre el gestor modal de etiquetas cromáticas para organizar hilos y productos."],
        ["Cámara", "Navegación / Captura", "Abre la cámara integrada (CameraX) para tomar fotografías de insumos, caras del producto o tejidos a analizar."],
        ["Galería", "Navegación / Captura", "Permite seleccionar una fotografía previamente guardada en la galería del teléfono."],
        ["Elegir de Productos", "Navegación", "Carga directamente una foto de cualquiera de los productos ya guardados en el catálogo para analizar sus puntos con IA."]
    ],
    [1800, 1700, 5000]
)

doc.add_heading_3("2.4 Uso de los Botones de Proceso")
doc.add_paragraph("Los botones de proceso permiten ejecutar operaciones sobre los registros y análisis dentro de cada módulo:")

doc.add_table(
    "Tabla 3. Botones de Proceso del Sistema",
    ["BOTÓN", "TIPO", "DESCRIPCIÓN"],
    [
        ["+ (Agregar)", "Botón de proceso", "Abre el formulario para registrar un nuevo insumo, un nuevo producto o una nueva prueba de validación."],
        ["Guardar (✓ / Disco)", "Botón de proceso", "Almacena de forma permanente en la base de datos local SQLite el insumo, producto o calibración ingresada."],
        ["Editar (Lápiz)", "Botón de proceso", "Permite modificar el nombre, cantidad, precio, etiquetas o fotografías de un registro existente."],
        ["Eliminar (Papelera)", "Botón de proceso", "Elimina un registro de la base de datos junto con sus archivos fotográficos locales tras confirmar la acción."],
        ["Vincular Insumos", "Botón de proceso", "Abre el selector de materiales para asociar qué hilos o agujas se usaron en la confección de un producto."],
        ["Analizar Tejido", "Botón de proceso", "Ejecuta la corrección de perspectiva y el algoritmo FFT 2D sobre el área delimitada para contar puntos y vueltas."],
        ["Copiar Patrón", "Botón de proceso", "Copia el patrón de construcción generado al portapapeles del teléfono para compartirlo por WhatsApp o notas."]
    ],
    [2000, 1600, 4900]
)

doc.add_heading_3("2.5 Módulo de Insumos y Etiquetas")
doc.add_paragraph("En la pestaña 'Insumos' el artesano controla todas las materias primas del taller:")
doc.add_numbered_item("1", "Registrar un insumo: Toca el botón '+', ingresa el nombre (ej. 'Lana algodón beige'), la cantidad disponible, la unidad (ovillos, gramos, metros, unidades) y notas adicionales.")
doc.add_numbered_item("2", "Foto del insumo: Toca el recuadro de fotografía para capturar una imagen con la cámara o elegirla de la galería.")
doc.add_numbered_item("3", "Etiquetas de color: Toca el icono de Etiqueta en la barra superior para crear categorías personalizadas (ej. 'Algodón', 'Aguja 3mm') con un color distintivo, y asígnalas al insumo.")
doc.add_numbered_item("4", "Búsqueda y detalle: Usa la barra superior para buscar por nombre o filtra tocando los chips de etiquetas. Al tocar un insumo verás su detalle completo y las piezas tejidas que lo utilizan.")

doc.add_heading_3("2.6 Módulo de Productos (6 Caras y Trazabilidad)")
doc.add_paragraph("En la pestaña 'Productos' se catalogan las prendas o piezas terminadas:")
doc.add_numbered_item("1", "Crear producto: Pulsa '+', escribe el nombre, precio de venta, dimensiones (ej. '25x20x10 cm') y descripción de la técnica.")
doc.add_numbered_item("2", "Captura guiada de 6 caras: Toca 'Capturar' para abrir el asistente fotográfico y registrar las vistas Frontal, Trasera, Izquierda, Derecha, Superior e Inferior (con cámara o galería).")
doc.add_numbered_item("3", "Vincular insumos: Pulsa 'Vincular Insumos' para seleccionar del inventario las lanas, hilos o agujas empleadas en la pieza.")
doc.add_numbered_item("4", "Detalle y carrusel: Al abrir un producto podrás deslizar entre sus 6 fotografías en el carrusel 2D, consultar el stock de los insumos usados o pulsar 'Contar Puntos con IA (FFT 2D)' para analizar una de sus fotos.")

doc.add_heading_3("2.7 Módulo de Conteo de Puntos con IA (FFT 2D) y Patrón de Construcción")
doc.add_paragraph("Para obtener la máxima precisión al contar puntos con Dot-Here, sigue estos pasos:")
doc.add_numbered_item("1", "Ingresa a la pestaña 'Contar (IA)' o abre un producto guardado y pulsa 'Contar Puntos con IA (FFT 2D)'.")
doc.add_numbered_item("2", "Toma una foto de frente sobre una superficie plana, con buena iluminación uniforme y sin arrugas en el tejido (o elige una foto de Galería / Productos Guardados).")
doc.add_numbered_item("3", "Selecciona el tipo de punto (Punto Bajo, Medio Punto, Punto Alto o Vareta Doble) o una firma calibrada previamente.")
doc.add_numbered_item("4", "Arrastra los 4 nodos circulares de las esquinas hasta enmarcar únicamente la zona rectangular del tejido regular.")
doc.add_numbered_item("5", "Pulsa 'Analizar Tejido'. En menos de 2 segundos verás la imagen rectificada, el espectro de Fourier, los puntos por vuelta, vueltas totales, metros de hilo estimados y el Patrón de Construcción sugerido.")
doc.add_numbered_item("6", "Si deseas ajustar el conteo o calibrar el consumo de hilo para tu marca de lana, despliega 'Calibración Manual', ingresa los valores reales y pulsa 'Guardar Firma y Calibración'.")

doc.add_figure_marker(
    "2",
    "Flujo de análisis de puntos y patrón de construcción en Dot-Here",
    [
        "[MARCADOR DE CAPTURA DE PANTALLA]",
        "Panel (a): Lienzo con los 4 nodos arrastrables delimitando el tejido.",
        "Panel (b): Pantalla de resultados mostrando espectro FFT, conteo y Patrón de Construcción."
    ],
    caption="Delimitación de perspectiva y visualización de resultados en el módulo Contar (IA)."
)

# ==========================================
# 3. BUENAS PRÁCTICAS
# ==========================================
doc.add_heading_2("3. Preguntas Frecuentes y Buenas Prácticas")
doc.add_bullet("¿Necesito internet para usar Dot-Here? No. Todas las funciones, incluyendo el inventario, catálogo y conteo de puntos por FFT 2D, funcionan 100 % sin conexión.")
doc.add_bullet("¿Qué tipo de tejidos se pueden analizar? Piezas planas de patrón regular (punto bajo, medio punto, punto alto). Tejidos muy calados o con curvatura extrema pueden presentar mayor margen de error.")
doc.add_bullet("¿Dónde se guardan mis fotos? Todas las imágenes se comprimen automáticamente y se almacenan de forma privada dentro del dispositivo.")

output_docx = "C:/Users/Pedro Esquea/.gemini/antigravity/scratch/crochet-app/Manual_de_Usuario_Dot_Here_V3.docx"
doc.save(output_docx)
print("Manual guardado en:", output_docx)
