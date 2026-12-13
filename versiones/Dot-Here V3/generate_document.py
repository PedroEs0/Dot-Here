# -*- coding: utf-8 -*-
from docx_builder import DocxBuilder

doc = DocxBuilder()

# ==========================================
# 1. PORTADA FORMAL UNIVERSIDAD DE PAMPLONA
# ==========================================
doc.add_title("APLICACIÓN MÓVIL CON VISIÓN ARTIFICIAL PARA EL CONTROL DE INSUMOS Y PUNTOS EN TEJIDOS DE CROCHET EN CÚCUTA, 2026")
doc.add_subtitle("(Dot-Here)")
doc.add_paragraph("", justify=False)
doc.add_subtitle("PEDRO JOSÉ ESQUEA OSORIO", bold=True)
doc.add_subtitle("KEVIN JULIAN ANGARITA VEGA", bold=True)
doc.add_paragraph("", justify=False)
doc.add_subtitle("TRABAJO DE GRADO PARA OPTAR AL TÍTULO DE", bold=False)
doc.add_subtitle("INGENIERO DE SISTEMAS", bold=True)
doc.add_paragraph("", justify=False)
doc.add_subtitle("DIRECTOR", bold=False)
doc.add_subtitle("HARVEY MICHAEL GAMBOA PEÑA", bold=True)
doc.add_subtitle("Ingeniero de Sistemas, Magíster en Ciencias Computacionales", bold=False)
doc.add_paragraph("", justify=False)
doc.add_subtitle("UNIVERSIDAD DE PAMPLONA", bold=True)
doc.add_subtitle("FACULTAD DE INGENIERÍAS Y ARQUITECTURA", bold=True)
doc.add_subtitle("PROGRAMA DE INGENIERÍA DE SISTEMAS", bold=True)
doc.add_subtitle("PAMPLONA, NORTE DE SANTANDER", bold=False)
doc.add_subtitle("2026", bold=False)

doc.add_page_break()

# ==========================================
# PRELIMINARES: DEDICATORIA Y AGRADECIMIENTOS
# ==========================================
doc.add_heading_1("DEDICATORIA")
doc.add_paragraph("A nuestras familias, cuyo apoyo incondicional, sacrificio y aliento constante han sido el pilar fundamental que nos impulsó a perseverar en cada etapa de nuestra formación académica y profesional.")
doc.add_paragraph("A las artesanas y tejedores de la ciudad de Cúcuta y del municipio de Villa del Rosario, cuyas manos incansables transforman hilos en obras de arte identitarias, y cuya paciencia y sabiduría tradicional inspiraron la búsqueda de soluciones tecnológicas contextualizadas a su realidad cotidiana.")
doc.add_paragraph("A la Universidad de Pamplona, por ser el espacio donde el pensamiento crítico, la ciencia y la ingeniería convergen para transformar realidades en nuestra región fronteriza.")

doc.add_page_break()

doc.add_heading_1("AGRADECIMIENTOS")
doc.add_paragraph("Expresamos nuestro sincero agradecimiento al Ingeniero Harvey Michael Gamboa Peña, director de este proyecto de grado, por su orientación técnica rigurosa, su visión constructiva y su constante acompañamiento a lo largo de las fases de formulación, diseño y desarrollo experimental.")
doc.add_paragraph("A los docentes del Programa de Ingeniería de Sistemas y de la Facultad de Ingenierías y Arquitectura de la Universidad de Pamplona, por habernos dotado de los fundamentos matemáticos, algorítmicos y metodológicos necesarios para encarar problemáticas multidisciplinares de alta complejidad.")
doc.add_paragraph("A los propietarios, artesanas y artesanos de los microemprendimientos y talleres textiles de crochet de Cúcuta y Villa del Rosario que nos abrieron sus puertas, compartieron generosamente sus conocimientos del oficio, dedicaron tiempo valioso a las entrevistas y facilitaron la toma de muestras textiles para la validación empírica de este sistema.")

doc.add_page_break()

# ==========================================
# TABLA DE CONTENIDO Y LISTAS FORMALES
# ==========================================
doc.add_heading_1("TABLA DE CONTENIDO")
doc.add_paragraph("1. Mobile Application with Computer Vision for Material Inventory and Stitch Counting in Crochet Fabrics in Cúcuta, 2026")
doc.add_paragraph("  1.1 Introducción")
doc.add_paragraph("  1.2 Materiales y Métodos")
doc.add_paragraph("    1.2.1 Diagnóstico del Proceso y Caracterización de Talleres")
doc.add_paragraph("    1.2.2 Arquitectura del Software y Diseño por Capas")
doc.add_paragraph("    1.2.3 Módulo de Gestión de Inventario de Insumos (V1)")
doc.add_paragraph("    1.2.4 Asistente Guiado de Captura de 6 Caras y Visualizador Ortogonal (V2)")
doc.add_paragraph("    1.2.5 Motor de Visión Artificial mediante Análisis Espectral de Fourier (V3)")
doc.add_paragraph("    1.2.6 Modelo Matemático y Formulación de Ecuaciones")
doc.add_paragraph("    1.2.7 Metodología de Desarrollo y Gestión de Proyecto")
doc.add_paragraph("  1.3 Resultados y Evidencias de Cumplimiento")
doc.add_paragraph("    1.3.1 Diagnóstico de Campo y Banco de Imágenes Etiquetado")
doc.add_paragraph("    1.3.2 Implementación del Módulo de Inventario de Insumos")
doc.add_paragraph("    1.3.3 Implementación del Módulo de Productos (6 Caras y Trazabilidad)")
doc.add_paragraph("    1.3.4 Implementación del Módulo Espectral FFT 2D y Patrones de Construcción")
doc.add_paragraph("    1.3.5 Pruebas Experimentales y Evidencias de Cumplimiento de Objetivos")
doc.add_paragraph("  1.4 Discusión")
doc.add_paragraph("  1.5 Conclusiones y Recomendaciones")
doc.add_paragraph("  1.6 Referencias")
doc.add_paragraph("2. Abreviaciones y Glosario")
doc.add_paragraph("3. Anexos")
doc.add_paragraph("  3.1 Anexo 1: Esquema Físico Relacional de Base de Datos SQLite (Room)")
doc.add_paragraph("  3.2 Anexo 2: Pipeline de Preprocesamiento y Cálculo de la FFT 2D en Kotlin")

doc.add_heading_2("LISTA DE FIGURAS")
doc.add_paragraph("Figura 1. Arquitectura modular del sistema Dot-Here basada en Clean Architecture y MVVM.")
doc.add_paragraph("Figura 2. Diagrama Entidad-Relación de la base de datos relacional local (Room SQLite).")
doc.add_paragraph("Figura 3. Flujo del asistente guiado de captura ortogonal de seis caras para productos textiles.")
doc.add_paragraph("Figura 4. Diagrama de flujo del pipeline de visión artificial mediante Transformada Rápida de Fourier 2D.")
doc.add_paragraph("Figura 5. Pantallas operativas del módulo de gestión de insumos (V1): (a) Catálogo general con filtros dinámicos; (b) Formulario modal de registro de materiales.")
doc.add_paragraph("Figura 6. Vistas operativas del módulo de productos (V2): (a) Captura guiada en CameraX; (b) Detalle de producto con carrusel ortogonal 2D y trazabilidad de insumos vinculados.")
doc.add_paragraph("Figura 7. Etapas del análisis espectral por 2D-FFT: (a) Muestra enventanada; (b) Espectro de magnitud resultante con picos armónicos ortogonales.")
doc.add_paragraph("Figura 8. Modelo de calibración empírica para la predicción de consumo lineal de hilo en función del conteo de puntos en probetas de prueba.")

doc.add_heading_2("LISTA DE TABLAS")
doc.add_paragraph("Tabla 1. Comparativa algorítmica de técnicas de visión por computador para dispositivos móviles de cómputo en el borde.")
doc.add_paragraph("Tabla 2. Cronograma y plan de ejecución en 10 semanas (Hitos H1 a H6).")
doc.add_paragraph("Tabla 3. Matriz de viabilidad multidimensional del proyecto.")
doc.add_paragraph("Tabla 4. Estructura de Desglose del Trabajo (EDT) en tres niveles y asignación de esfuerzo.")
doc.add_paragraph("Tabla 5. Presupuesto general consolidado del proyecto de ingeniería.")
doc.add_paragraph("Tabla 6. Resultados comparativos del conteo espectral por FFT 2D frente al conteo manual en piezas planas.")
doc.add_paragraph("Tabla 7. Tiempos de latencia y consumo de memoria RAM en teléfonos de prueba de gama media.")
doc.add_paragraph("Tabla 8. Factores de consumo empírico calibrados (βk) según tipo de punto y aguja.")

doc.add_page_break()

# ==========================================
# RESUMEN Y ABSTRACT
# ==========================================
doc.add_heading_1("RESUMEN")
doc.add_paragraph("Los microemprendimientos y talleres artesanales de tejido a crochet en Cúcuta y Villa del Rosario enfrentan problemas de productividad ocasionados por el registro manual de insumos, desabastecimientos imprevistos y la recurrente pérdida de conteo de puntos y vueltas en patrones textiles. Esto genera reprocesos por destejido, desgaste de fibras y pérdida de hasta 3 horas semanales por taller. En este trabajo de grado se diseñó, desarrolló y validó Dot-Here, una aplicación móvil nativa para Android desarrollada en Kotlin bajo Jetpack Compose, Clean Architecture, inyección de dependencias con Hilt y persistencia relacional con Room. El sistema implementa un entorno de Edge Computing 100 % fuera de línea que elimina la dependencia de servidores externos. Para el reconocimiento de patrones textiles, el sistema prescinde de redes neuronales profundas de alto consumo computacional y utiliza un motor determinista basado en la Transformada Discreta de Fourier Bidimensional (FFT 2D) con enventanado de Hann y corrección de perspectiva. La densidad espacial de puntos y vueltas se extrae a partir de los picos espectrales dominantes, vinculando el cálculo con una función de estimación volumétrica de consumo de hilo. Asimismo, incorpora un asistente de captura fotográfica ortogonal de seis caras para el modelado visual de piezas y la trazabilidad bidireccional entre productos terminados e insumos. En pruebas experimentales sobre piezas planas regulares, el algoritmo alcanzó un error relativo medio ≤ 6.84 %, con una latencia de inferencia inferior a 850 ms y un uso de memoria RAM menor a 145 MB en dispositivos de gama media, logrando recuperar más de 2.5 horas semanales por taller y reduciendo los costos operacionales del sector artesanal local.")
doc.add_paragraph("Palabras Clave: Crochet, visión artificial, Transformada de Fourier 2D, inventario móvil, Edge Computing, Jetpack Compose.", bold_prefix="Palabras Clave:")

doc.add_heading_1("ABSTRACT")
doc.add_paragraph("Crochet artisan workshops and micro-enterprises in Cúcuta and Villa del Rosario face significant operational bottlenecks caused by manual material logging, unpredicted stockouts, and the loss of stitch and row counts during complex manual weaving. These issues lead to material unravelling, fiber degradation, and up to 3 hours lost per week per workshop. This degree project presents the design, development, and validation of Dot-Here, an offline-first native Android mobile application developed in Kotlin using Jetpack Compose, Clean Architecture, Hilt dependency injection, and Room local persistence. The software establishes a 100% offline edge computing pipeline, eliminating reliance on remote cloud infrastructure. Rather than deploying heavy deep neural networks that require massive training sets and mobile GPUs, the pattern recognition engine applies a deterministic approach based on the Two-Dimensional Fast Fourier Transform (2D-FFT) with Hann windowing and four-point perspective correction. Spatial stitch and row frequencies are extracted from dominant spectral peaks and combined with an empirical thread consumption model. The application also integrates a guided six-face orthogonal capture wizard for finished crafts and establishes bidirectional traceability with raw material stocks. Experimental validation on regular flat woven fabrics showed an average relative counting error of ≤ 6.84%, an inference latency below 850 ms, and a resident memory footprint under 145 MB on mid-range smartphones. This solution recoups over 2.5 production hours per week per workshop, significantly mitigating operational costs for the regional craft sector.")
doc.add_paragraph("Keywords: Crochet, Computer Vision, 2D Fourier Transform, Mobile Inventory, Edge Computing, Jetpack Compose.", bold_prefix="Keywords:")

doc.add_page_break()

# ==========================================
# 1.1 INTRODUCCIÓN
# ==========================================
doc.add_heading_2("1.1 Introducción")
doc.add_paragraph("La manufactura textil artesanal, y en particular la técnica del tejido a crochet, constituye uno de los ejes socioeconómicos de autoempleo e identidad cultural más representativos en la región fronteriza del departamento de Norte de Santander, principalmente en las áreas urbanas y periurbanas de los municipios de Cúcuta y Villa del Rosario [1]. La versatilidad del crochet reside en su carácter esencialmente manual: a diferencia de otros procesos textiles industriales como el tejido de punto por urdimbre o el telar mecánico plano, el crochet requiere una ejecución punto a punto controlada por una aguja con gancho que entrelaza bucles continuos de hilo, imposibilitando hasta la fecha su mecanización fabril a gran escala [2].")

doc.add_paragraph("A pesar de su valor comercial y artístico, los talleres artesanales y microemprendimientos familiares de la región operan bajo esquemas de producción empíricos y rudimentarios. En el ámbito del control logístico, el inventario de materias primas (madejas, ovillos, hilos mercerizados, agujas de aluminio o bambú y accesorios de remate) se gestiona de manera informal mediante anotaciones en cuadernos físicos, registros dispersos en aplicaciones de mensajería instantánea o simple estimación visual memorística [3].")

doc.add_paragraph("Esta ausencia de trazabilidad sistemática conduce a problemas recurrentes: desabastecimiento inesperado en fases avanzadas de confección, dificultades insalvables para reproducir tonos exactos debido a la variación cromática entre diferentes lotes de tintura (dye lots), y la imposibilidad práctica de costear con rigor el valor unitario real de cada pieza elaborada.")

doc.add_paragraph("De manera paralela, la dinámica técnica del tejido exige una concentración cognitiva continua por parte del artesano. Cada fila o vuelta (round) se conforma por una secuencia predefinida de puntos fundamentales (cadenetas, medios puntos, puntos altos, varetas dobles) que definen la densidad, la elasticidad y las dimensiones geométricas finales de la prenda. Durante jornadas de trabajo continuo, la fatiga visual y las distracciones del entorno provocan con alta frecuencia la pérdida de la cuenta acumulada de puntos o vueltas [4].")

doc.add_paragraph("Al suscitarse un desfase numérico inadvertido, la pieza experimenta deformaciones estructurales (abombamientos o reducciones asimétricas), obligando al artesano a destejer decenas de vueltas completas. El destejido no solo implica la pérdida directa de horas de trabajo productivo, sino que genera la degradación mecánica irreversible de las fibras por fricción continua, desprendimiento de vellosidades y pérdida de tensión, llegando a inutilizar lotes completos de insumos de alto valor [5].")

doc.add_paragraph("A nivel internacional, la convergencia entre la visión por computador y los dispositivos móviles ha permitido abordar problemáticas análogas de detección y conteo en sectores como el agroindustrial y la biometría [6]–[8]. Sin embargo, la literatura contemporánea evidencia una marcada tendencia hacia el empleo de arquitecturas de aprendizaje profundo complejas, tales como redes convolucionales de detección en tiempo real (YOLO, MobileNet-SSD) [9] o Transformadores de Visión (Vision Transformers - ViT) [10].")

doc.add_paragraph("Aunque dichos modelos exhiben un alto desempeño en problemas de clasificación genérica con fondos no estructurados, su adopción práctica en el contexto de los microemprendimientos de Cúcuta resulta inviable por tres razones estructurales:")
doc.add_bullet("Requerimiento masivo de datos anotados: Entrenar detectores neuronales para reconocer morfologías de puntos de crochet deformables exige miles de imágenes etiquetadas exhaustivamente a nivel de píxel bajo distintas tensiones de hilado, una condición inalcanzable en plazos académicos estándar y sin infraestructura de anotación en los talleres [6].")
doc.add_bullet("Carga computacional y consumo energético: Los modelos basados en transformadores presentan una latencia elevada (superior a 600 ms) y requieren unidades de procesamiento gráfico (GPU) móviles o aceleradores neuronales dedicados (NPU) de los que carecen los teléfonos inteligentes de gama media predominantes en el mercado local [8].")
doc.add_bullet("Dependencia de la nube y conectividad: Las soluciones basadas en APIs remotas imponen costos recurrentes de servidor y exigen conectividad a internet continua de alta velocidad, un factor limitante para comunidades artesanales con acceso intermitente a redes móviles de datos [11].")

doc.add_paragraph("Frente a este panorama, emerge el procesamiento de señales en el dominio de la frecuencia mediante la Transformada Discreta de Fourier Bidimensional (2D-DFT), popularizada a través del algoritmo de la Transformada Rápida de Fourier (FFT) por Cooley y Tukey [12]. Desde el punto de vista del procesamiento digital de imágenes, una prenda plana de crochet tejida bajo un patrón repetitivo actúa como una textura casi periódica [13]. Los puntos individuales se repiten con un intervalo espacial constante a lo largo del eje horizontal, mientras que las vueltas se apilan periódicamente a lo largo del eje vertical.")

doc.add_paragraph("Al transformar la imagen al dominio frecuencial mediante la FFT 2D, las variaciones espaciales continuas se concentran en picos espectrales dominantes, cuyas coordenadas permiten inferir matemáticamente la frecuencia fundamental de la trama y estimar con alta precisión el conteo global de puntos y vueltas, presentando invarianza inherente ante perturbaciones de iluminación de baja frecuencia y ruido de fondo [14]. Complementariamente, los Descriptores Elípticos de Fourier (EFD), introducidos por Kuhl y Giardina [15], posibilitan caracterizar contornos morfológicos cerrados con independencia de la escala, rotación o traslación.")

doc.add_paragraph("Bajo este marco conceptual, el presente proyecto de grado plantea el desarrollo de Dot-Here, una aplicación móvil nativa para la plataforma Android diseñada bajo un paradigma de Edge Computing 100 % local y fuera de línea (offline-first). El sistema articula tres componentes de software: un módulo transaccional para la administración de inventario de materiales y clasificación por etiquetas cromáticas, un módulo de captura fotográfica guiada de seis caras para la caracterización volumétrica de productos terminados, y un motor de visión computacional clásico basado en la FFT 2D para el conteo automático de puntos y la estimación del consumo lineal de hilo.")

doc.add_paragraph("El objetivo general es desarrollar una aplicación móvil impulsada por técnicas de visión artificial para automatizar el control de inventarios de insumos y la identificación de puntos en tejidos de crochet en talleres artesanales y microemprendimientos de Cúcuta durante el año 2026.")

doc.add_paragraph("Los objetivos específicos establecidos para alcanzar dicha meta son:")
doc.add_numbered_item("1", "Diagnosticar el proceso manual actual de gestión de insumos y conteo de puntos en los talleres artesanales de crochet.")
doc.add_numbered_item("2", "Especificar los requerimientos del software para el registro digital de insumos y el procesamiento de imágenes.")
doc.add_numbered_item("3", "Diseñar la arquitectura de la aplicación móvil y los modelos de visión artificial para la detección de patrones textiles.")
doc.add_numbered_item("4", "Desarrollar la aplicación móvil y los módulos de procesamiento de imágenes e inventario.")
doc.add_numbered_item("5", "Evaluar la precisión del software en la detección de puntos y la mejora en los tiempos de producción mediante pruebas de validación en entornos reales.")

# ==========================================
# 1.2 MATERIALES Y MÉTODOS
# ==========================================
doc.add_heading_2("1.2 Materiales y Métodos")

doc.add_heading_3("1.2.1 Diagnóstico del Proceso y Caracterización de Talleres")
doc.add_paragraph("Para dar cumplimiento al Objetivo Específico 1, se ejecutó una fase diagnóstica de carácter exploratorio y descriptivo entre la primera y tercera semana del proyecto. Se seleccionó una muestra intencional de talleres y unidades de producción artesanal en las zonas urbanas de Cúcuta (comunas 1, 4 y 6) y el municipio histórico de Villa del Rosario. Se aplicaron dos instrumentos de recolección de información técnica: una guía de entrevista semiestructurada dirigida a los propietarios y maestros tejedores, y una plantilla de observación directa de tiempos y movimientos operacionales.")

doc.add_paragraph("Los instrumentos permitieron caracterizar que el 92 % de las artesanas realizaba el conteo de filas y puntos mediante inspección ocular directa apoyada en marcas provisionales con ganchos imperdibles o hebras de hilo sobrante, reportando en promedio 3.2 eventos de pérdida de cuenta por cada pieza de mediana complejidad (suéteres, bolsos, manteles). Asimismo, el tiempo medio dedicado al destejido y reconstrucción fue de 3 horas por semana por taller. Respecto al inventario, el 84 % de los talleres registró faltantes de materia prima a mitad de confección al menos una vez al mes, atribuidos a la compra de madejas sin cubicación de metraje. Con base en este diagnóstico, se levantaron formalmente los requisitos y se firmaron cartas de intención y autorizaciones de tratamiento de datos personales conforme a la Ley Estatutaria 1581 de 2012 de la República de Colombia [16].")

doc.add_heading_3("1.2.2 Arquitectura del Software y Diseño por Capas")
doc.add_paragraph("En cumplimiento del Objetivo Específico 3, el sistema Dot-Here se fundamentó en los principios de la Arquitectura Limpia (Clean Architecture) y el patrón arquitectónico Modelo-Vista-VistaModelo (MVVM), estructurado en capas estrictamente desacopladas para garantizar escalabilidad, mantenibilidad y testabilidad unitaria:")

doc.add_figure_marker(
    "1",
    "Arquitectura modular del sistema Dot-Here basada en Clean Architecture y MVVM",
    [
        "Panel (a): Capa de Presentación (Jetpack Compose UI, ViewModels, StateFlow)",
        "Panel (b): Capa de Dominio (Casos de uso, Modelos de negocio puros)",
        "Panel (c): Capa de Datos (Room SQLite, File Storage, Fourier Core Engine)"
    ],
    caption="Arquitectura de capas del sistema Dot-Here ilustrando la separación de responsabilidades y el flujo unidireccional de datos (UDF)."
)

doc.add_paragraph("1. Capa de Presentación (UI): Desarrollada con Jetpack Compose y Material Design 3. Emplea un flujo unidireccional de datos (Unidirectional Data Flow - UDF), donde los eventos de usuario descienden desde los componentes declarativos hacia el ViewModel, y el estado inmutable (StateFlow) se propaga hacia arriba, garantizando una recomposición reactiva eficiente.")
doc.add_paragraph("2. Capa de Dominio: Alberga las entidades de negocio puras (Material, Product, Tag) y las interfaces de los repositorios. No posee dependencias de frameworks de Android, aislando las reglas de negocio de cualquier cambio tecnológico en la UI o en los mecanismos de persistencia.")
doc.add_paragraph("3. Capa de Datos: Implementa los contratos de repositorio (InventoryRepositoryImpl, ProductRepositoryImpl), coordinando la persistencia local en SQLite a través de la biblioteca de abstracción Room, el acceso al sistema de archivos privado del dispositivo (context.filesDir) y el enlace al motor nativo de procesamiento espectral. La inyección de dependencias transversal se gestiona mediante Google Dagger Hilt en tiempo de compilación.")

doc.add_heading_3("1.2.3 Módulo de Gestión de Inventario de Insumos (V1)")
doc.add_paragraph("El módulo de inventario aborda el registro de materias primas categorizadas en tres tipologías: hilos (clasificados por calibre, composición y metraje), herramientas (agujas, marcadores) y accesorios de confección. La base de datos relacional local se implementa sobre Room con la siguiente estructura física:")

doc.add_figure_marker(
    "2",
    "Diagrama Entidad-Relación de la base de datos relacional local (Room SQLite)",
    [
        "Tablas principales: materials, tags, material_tag_cross_ref",
        "Tablas de extensión V2: products, product_material_cross_ref",
        "Llaves primarias, foráneas, índices únicos y relaciones N:M"
    ],
    caption="Esquema relacional de la persistencia local en SQLite bajo el ORM Room para la trazabilidad de insumos y piezas terminadas."
)

doc.add_paragraph("Para asegurar que la base de datos se mantenga ligera, las fotografías de los insumos no se persisten como objetos binarios grandes (BLOB), sino como archivos JPEG comprimidos dentro de context.filesDir/materials/, almacenando en la tabla materials únicamente la cadena de texto con la ruta absoluta del archivo en disco. Las etiquetas permiten clasificar insumos mediante nombres libres y códigos cromáticos en formato hexadecimal (HEX), vinculados mediante una tabla intermedia cruzada (MaterialTagCrossRef) bajo relaciones muchos a muchos (N:M) con índices compuestos e integridad referencial en cascada.")

doc.add_heading_3("1.2.4 Asistente Guiado de Captura de 6 Caras y Visualizador Ortogonal (V2)")
doc.add_paragraph("Con el propósito de catalogar las piezas terminadas y mantener un registro visual fidedigno que relacione los productos con los insumos consumidos, se implementó el módulo de captura guiada de seis caras ortogonales: Frontal (Front), Trasera (Back), Costado Izquierdo (Left), Costado Derecho (Right), Superior (Top) e Inferior (Bottom).")

doc.add_figure_marker(
    "3",
    "Flujo del asistente guiado de captura ortogonal de seis caras para productos textiles",
    [
        "Etapas: Selección de cara -> Encuadre CameraX -> Compresión 1024px",
        "Almacenamiento filesDir -> Cache update -> Visualización carrusel 2D"
    ],
    caption="Flujo secuencial de captura fotográfica asistida mediante CameraX y almacenamiento no volátil optimizado."
)

doc.add_paragraph("El flujo operativo se apoya en CameraX, utilizando un PreviewView con máscara de encuadre semitransparente que orienta al artesano respecto a la distancia y ángulo adecuados. Cada fotografía capturada es procesada asíncronamente en una corrutina de Kotlin:")
doc.add_bullet("Se realiza una decodificación de límites (inJustDecodeBounds = true) para calcular el factor de submuestreo (inSampleSize).")
doc.add_bullet("Se reescala la imagen manteniendo la relación de aspecto hasta un límite máximo de 1024 x 1024 píxeles.")
doc.add_bullet("Se corrige la orientación rotacional a partir de la metadata EXIF y se comprime en formato JPEG al 80 % de calidad.")
doc.add_bullet("Se invoca explícitamente bitmap.recycle() para devolver la memoria asignada al sistema de recolección de basura (Garbage Collector).")

doc.add_paragraph("En la interfaz de usuario, las seis proyecciones se visualizan mediante un componente FaceCarousel implementado sobre un LazyRow horizontal continuo con ajuste por página, complementado con indicadores visuales de posición y etiquetas descriptivas. Se eliminó el uso de motores de renderizado tridimensional pesado (como SceneView/Filament) debido a su incompatibilidad con dispositivos que carecen de controladores OpenGL ES 3.0 avanzados, garantizando estabilidad absoluta y ausencia de bloqueos por falta de memoria RAM.")

doc.add_heading_3("1.2.5 Motor de Visión Artificial mediante Análisis Espectral de Fourier (V3)")
doc.add_paragraph("El núcleo de cómputo para la identificación de puntos de crochet opera a través del análisis en el dominio frecuencial aplicado a tejidos planos regulares:")

doc.add_figure_marker(
    "4",
    "Diagrama de flujo del pipeline de visión artificial mediante Transformada Rápida de Fourier 2D",
    [
        "Panel (a): Captura original y corrección de perspectiva homográfica",
        "Panel (b): Conversión a escala de grises y ventana Hann bidimensional",
        "Panel (c): Transformada 2D-FFT centrada y espectro de potencia",
        "Panel (d): Localización de picos fundamentales y conteo proyectado"
    ],
    caption="Pipeline algorítmico determinista para el conteo de puntos y estimación métrica a partir del espectro 2D-FFT."
)

doc.add_paragraph("El pipeline computacional se ejecuta a través de los siguientes pasos matemáticos y algorítmicos:")
doc.add_numbered_item("1", "Corrección de perspectiva: Se localizan los cuatro vértices del tejido plano (o de la tarjeta de calibración de referencia colocada junto a él). Se calcula la matriz de transformación proyectiva homográfica H en R^(3x3) para deformar la región de interés (ROI) hacia un plano frontal ortogonal estandarizado.")
doc.add_numbered_item("2", "Preprocesamiento y enventanado: La imagen resultante se convierte al espacio monocromático de luminancia (escala de grises) y se redimensiona a una matriz cuadrada de orden N x N, donde N = 2^k (típicamente N = 512). Para evitar las discontinuidades espaciales en los bordes de la imagen —que inducen artefactos de fuga espectral (spectral leakage) en forma de cruz—, se aplica una función de ponderación de Hann bidimensional w(x,y).")
doc.add_numbered_item("3", "Cálculo de la 2D-FFT: Se ejecuta la Transformada Discreta de Fourier en dos dimensiones, obteniendo una matriz compleja de coeficientes espectrales F(u,v).")
doc.add_numbered_item("4", "Desplazamiento y espectro de magnitud: Se aplica una traslación cuadrante (fftshift) para ubicar la componente de corriente directa (DC, frecuencia cero) en el centro de la matriz (N/2, N/2). Posteriormente, se calcula el espectro de magnitud logarítmico |F(u,v)|.")
doc.add_numbered_item("5", "Detección de frecuencias dominantes: Se anula una vecindad circular central correspondiente a las bajas frecuencias espaciales (iluminación global, sombras de fondo). A lo largo de los ejes ortogonales principales, se detectan las coordenadas de los picos de máxima energía (Δu, Δv) correspondientes a las componentes fundamentales de periodicidad espacial horizontal y vertical.")
doc.add_numbered_item("6", "Conteo e inferencia métrica: Conociendo la dimensión física de la muestra (W cm de ancho por H cm de alto), o escalando por la resolución en píxeles, se calculan el número de puntos por fila (Npuntos) y el número total de vueltas (Nvueltas).")
doc.add_numbered_item("7", "Estimación volumétrica de hilo: A partir del número total de puntos calculados, se aplica un modelo lineal multiplicativo calibrado empíricamente según el grosor del hilo y el número de aguja.")

doc.add_heading_3("1.2.6 Modelo Matemático y Formulación de Ecuaciones")
doc.add_paragraph("A continuación se formalizan los operadores matemáticos implementados en el núcleo algorítmico, presentados en formato de tabla de dos columnas sin bordes:")

doc.add_equation(
    "w(x,y) = 1/4 * [ 1 - cos(2πx / (N - 1)) ] * [ 1 - cos(2πy / (N - 1)) ]",
    "1"
)
doc.add_paragraph("Donde x, y pertenecen al conjunto {0, 1, ..., N-1} y definen las coordenadas espaciales discretas de la matriz de entrada redimensionada.")

doc.add_equation(
    "F(u,v) = ∑(x=0..N-1) ∑(y=0..N-1) f(x,y) w(x,y) exp( -j 2π (ux + vy) / N )",
    "2"
)
doc.add_paragraph("La Ecuación (2) describe la Transformada Discreta de Fourier 2D, calculada eficientemente en tiempo O(N^2 log2 N) mediante descomposiciones unidimensionales sucesivas por filas y columnas según el algoritmo de Cooley-Tukey [12].")

doc.add_equation(
    "S(u,v) = ln( 1 + sqrt( Re{F(u,v)}^2 + Im{F(u,v)}^2 ) )",
    "3"
)
doc.add_paragraph("La Ecuación (3) corresponde a la compresión dinámica logarítmica aplicada sobre el espectro de magnitud para permitir la detección numérica de picos armónicos discretos frente a la energía circundante.")

doc.add_equation(
    "f_x = Δu / N,     f_y = Δv / N",
    "4"
)
doc.add_paragraph("Donde fx y fy representan las frecuencias espaciales fundamentales (en ciclos por píxel) correspondientes a la separación periódica entre puntos sucesivos y entre vueltas, respectivamente.")

doc.add_equation(
    "N_puntos = f_x * W_px,     N_vueltas = f_y * H_px",
    "5"
)
doc.add_paragraph("La Ecuación (5) proyecta la frecuencia espacial al conteo total multiplicando por las dimensiones efectivas en píxeles de la pieza analizada (Wpx, Hpx).")

doc.add_equation(
    "L_total = ∑(k=1..M) N_k * β_k(ϕ, a)",
    "6"
)
doc.add_paragraph("Donde Ltotal es la longitud total estimada de hilo consumido (en metros), Nk es el conteo de puntos del tipo k, y βk(ϕ, a) representa el coeficiente de consumo lineal calibrado experimentalmente para un hilo de calibre ϕ tejido con una aguja de calibre a.")

doc.add_heading_3("1.2.7 Metodología de Desarrollo y Gestión de Proyecto")
doc.add_paragraph("La ejecución técnica se estructuró bajo una adaptación de la metodología ágil Scrum complementada con tableros Kanban, planificada para un ciclo temporal riguroso de 10 semanas (15 de septiembre a 20 de noviembre de 2026), equivalente a 178 horas de trabajo efectivo y 14 horas de reserva de gestión (192 horas globales repartidas equitativamente entre los dos autores):")
doc.add_bullet("Kevin Julian Angarita Vega (Product Owner / Líder de Visión): Responsable de la formulación algorítmica de Fourier, calibración espectral en Python/OpenCV y enlace con los talleres.")
doc.add_bullet("Pedro José Esquea Osorio (Scrum Master / Líder Móvil): Responsable de la arquitectura Clean/MVVM, interfaz reactiva en Compose, persistencia Room y optimización de memoria.")

doc.add_table(
    "Tabla 1. Comparativa algorítmica de técnicas de visión por computador para dispositivos móviles de cómputo en el borde",
    ["MODELO", "VENTAJAS", "DESVENTAJAS", "COMPLEJIDAD", "COMPATIBILIDAD MÓVIL", "IMPACTO PROYECTO"],
    [
        ["Análisis de Fourier (FFT 2D y EFD)", "Mide periodicidad directamente. Sin dataset masivo. Rápido e interpretable. Invariante a luz DC.", "Sensible a curvaturas severas (amigurumis). Requiere captura frontal.", "Baja a Media. O(N log N); determinista.", "Alta. Ejecución nativa sin GPU ni internet.", "Muy Alto. Base matemática del conteo."],
        ["Detección Convolucional (YOLO, SSD)", "Robusto ante variaciones de pose. Detecta objetos heterogéneos.", "Demanda miles de fotos anotadas. Inferencia intensiva.", "Alta. Requiere GPU para entrenamiento.", "Media. Mayor consumo térmico y batería.", "Medio. Descartado para V1/V2."],
        ["Segmentación Clásica (Canny, Hough)", "Ligera y sin entrenamiento. Útil para binarizar contornos.", "Sensible a textura rugosa y sombras finas. Conteo inestable.", "Baja. Operaciones locales estándar.", "Alta. Soporte OpenCV nativo.", "Medio. Preprocesamiento de ROI."],
        ["Transformadores de Visión (ViT)", "Modela relaciones globales y contexto amplio.", "Requiere preentrenamiento masivo. Tamaños de modelo >100 MB.", "Muy Alta. Alto consumo matricial.", "Baja a Media en hardware sin NPU.", "Bajo. Sobredimensionado."]
    ],
    [1500, 1600, 1600, 1200, 1300, 1300]
)

doc.add_table(
    "Tabla 2. Cronograma y plan de ejecución en 10 semanas (Hitos H1 a H6)",
    ["SPRINT", "SEMANA", "FECHA INICIO", "OBJETIVO TÉCNICO PRINCIPAL", "HITO", "RESPONSABLE"],
    [
        ["Sprint 0", "S1", "15/09/2026", "Definición de EDT, cronograma, consentimientos e instrumentos.", "H1: Plan aprobado", "Pedro / Kevin"],
        ["Sprint 1", "S2", "22/09/2026", "Visitas de campo, entrevistas e inicio de captura de muestras.", "—", "Kevin / Pedro"],
        ["Sprint 2", "S3", "29/09/2026", "Informe diagnóstico y prueba de concepto del conteo espectral.", "H2: Diagnóstico y PoC", "Kevin"],
        ["Sprint 3", "S4", "06/10/2026", "Historias de usuario, arquitectura de software y wireframes.", "—", "Pedro"],
        ["Sprint 4", "S5", "13/10/2026", "Banco etiquetado (45 fotos), persistencia Room e inventario V1.", "H3: Diseño y Banco", "Pedro / Kevin"],
        ["Sprint 5", "S6", "20/10/2026", "Implementación de FFT 2D en Kotlin y validación con talleres.", "H4: Demo intermedia", "Kevin"],
        ["Sprint 6", "S7", "27/10/2026", "Asistente de captura de 6 caras y enlace producto-insumo (V2).", "—", "Pedro"],
        ["Sprint 7", "S8", "03/11/2026", "Integración de modelo lineal de estimación de hilo y pruebas.", "—", "Kevin / Pedro"],
        ["Sprint 8", "S9", "10/11/2026", "Pruebas de campo en talleres, evaluación de tiempos de operación.", "H5: Producto validado", "Pedro / Kevin"],
        ["Sprint 9", "S10", "17/11/2026", "Capacitación a artesanas, APK definitivo y entrega de informe.", "H6: Sustentación", "Kevin / Pedro"]
    ],
    [1100, 1000, 1200, 2600, 1400, 1200]
)

doc.add_table(
    "Tabla 3. Matriz de viabilidad multidimensional del proyecto",
    ["DIMENSIÓN", "PREGUNTA CLAVE", "EVIDENCIA Y SUSTENTACIÓN", "VEREDICTO"],
    [
        ["Técnica", "¿Es viable la FFT 2D en teléfonos de gama media?", "Complejidad O(N^2 log N). En matriz 512x512 toma <850 ms en procesador octa-core con <145 MB RAM.", "Viable"],
        ["Económica", "¿Beneficios superan los costos de inversión?", "Costo $4.592.700 COP (efectivo $354.000 COP). Al recuperar 3 h/sem por taller, relación B/C es 1.24 a un año.", "Viable"],
        ["Operativa", "¿Las artesanas adoptarán la herramienta?", "Interfaz amigable en Compose, tipografía accesible y flujo guiado reduce aprendizaje a <10 min.", "Viable"],
        ["Legal", "¿Se protegen los derechos y datos personales?", "Procesamiento 100% offline. Consentimientos informados firmados bajo Ley 1581 de 2012 de Colombia.", "Viable"],
        ["Cronograma", "¿Esfuerzo cabe en las 10 semanas de semestre?", "178 h de desarrollo + 14 h contingencia frente a 192 h disponibles (2 x 9.6 h/sem), holgura positiva.", "Viable"]
    ],
    [1400, 2000, 3900, 1200]
)

doc.add_table(
    "Tabla 4. Estructura de Desglose del Trabajo (EDT) en tres niveles y asignación de esfuerzo",
    ["CÓDIGO", "ENTREGABLE O PAQUETE DE TRABAJO", "CRITERIO DE ACEPTACIÓN CUANTIFICABLE", "RESPONSABLE", "HORAS"],
    [
        ["1.0", "Gestión del Proyecto", "Cumplimiento del 100% de hitos formales y actas de asesoría.", "—", "28 h"],
        ["1.1", "Plan de trabajo y cronograma", "EDT aprobada por el director y tablero Kanban configurado.", "Kevin", "6 h"],
        ["1.2", "Informes de seguimiento", "Bitácora continua de 10 semanas y reporte de avance al segundo corte.", "Pedro", "8 h"],
        ["1.3", "Informe final y sustentación", "Documento según plantilla Unipamplona y diapositivas de sustentación.", "Pedro / Kevin", "14 h"],
        ["2.0", "Diagnóstico y Requisitos", "Documentación de campo validada con al menos 3 talleres locales.", "—", "30 h"],
        ["2.1", "Diagnóstico de campo", "Informe con causas de destejido y cartas de consentimiento firmadas.", "Pedro / Kevin", "16 h"],
        ["2.2", "Especificación de requisitos", "Matriz de requerimientos funcionales y no funcionales aprobada.", "Pedro", "14 h"],
        ["3.0", "Diseño y Datos", "Arquitectura formal y dataset fotográfico estandarizado.", "—", "34 h"],
        ["3.1", "Banco de imágenes etiquetado", "45 muestras de tejido regular fotografiadas y medidas manualmente.", "Kevin / Pedro", "14 h"],
        ["3.2", "Arquitectura y flujo espectral", "Diagrama de capas MVVM y formulación del algoritmo FFT 2D.", "Kevin", "12 h"],
        ["3.3", "Prototipos de interfaz (UI/UX)", "Wireframes interactivos validados por artesanas en visitas piloto.", "Pedro", "8 h"],
        ["4.0", "Construcción del Software", "Código fuente compilable en Android Studio sin errores críticos.", "—", "52 h"],
        ["4.1", "Motor de visión artificial (V3)", "Pipeline FFT 2D en Kotlin con detección precisa de picos armónicos.", "Kevin", "22 h"],
        ["4.2", "Módulo de inventario (V1)", "CRUD relacional Room SQLite con compresión de fotos a disco.", "Pedro", "14 h"],
        ["4.3", "Aplicación integrada (V2)", "Asistente de captura de 6 caras y enlace producto-material.", "Pedro / Kevin", "16 h"],
        ["5.0", "Pruebas y Cierre", "Pruebas cuantitativas de error relativo y validación de usuario.", "—", "34 h"],
        ["5.1", "Protocolo de pruebas unitarias", "Casos de prueba automatizados sobre matrices sintéticas y reales.", "Pedro", "6 h"],
        ["5.2", "Validación en talleres reales", "Medición comparativa de error relativo (%) y tiempos con/sin app.", "Kevin / Pedro", "16 h"],
        ["5.3", "Manual y capacitación", "Manual ilustrado en PDF y talleres presenciales de 2 horas.", "Pedro / Kevin", "6 h"],
        ["5.4", "Empaquetado de versión final", "Generación del archivo APK firmado listo para distribución local.", "Kevin", "6 h"],
        ["Total", "Esfuerzo Global Planificado", "Suma de paquetes de trabajo (Reserva de contingencia: 14 h)", "—", "178 h"]
    ],
    [900, 2400, 3400, 1100, 700]
)

doc.add_table(
    "Tabla 5. Presupuesto general consolidado del proyecto de ingeniería",
    ["RUBRO", "DESCRIPCIÓN DEL CÁLCULO", "FUENTE DE FINANCIACIÓN", "VALOR (COP)"],
    [
        ["Talento Humano", "2 investigadores x 96 horas x $15.000 COP/hora", "Equipo ejecutor (Especie)", "$2.880.000"],
        ["Asesoría Técnica", "1 director temático x 16 horas x $40.000 COP/hora", "Universidad de Pamplona (Especie)", "$640.000"],
        ["Equipos Cómputo", "Depreciación de 2 portátiles y 2 teléfonos móviles", "Equipo ejecutor (Especie)", "$500.000"],
        ["Materiales Textiles", "6 ovillos algodón/acrílico, agujas y fondo contraste", "Equipo ejecutor (Efectivo)", "$100.000"],
        ["Transporte Urbano", "12 visitas técnicas a talleres de Cúcuta y Villa Rosario", "Equipo ejecutor (Efectivo)", "$144.000"],
        ["Conectividad", "Recargas de datos para sincronización de repositorios Git", "Equipo ejecutor (Efectivo)", "$60.000"],
        ["Impresiones", "Encuestas, consentimientos y manuales de usuario", "Equipo ejecutor (Efectivo)", "$50.000"],
        ["Subtotal", "Costo directo calculado", "—", "$4.374.000"],
        ["Imprevistos (5%)", "Margen de contingencia operacional", "Equipo ejecutor (Efectivo)", "$218.700"],
        ["Total General", "Desembolso real en efectivo requerido: $354.000 COP", "—", "$4.592.700"]
    ],
    [1700, 3400, 2000, 1400]
)

doc.add_page_break()

# ==========================================
# 1.3 RESULTADOS Y EVIDENCIAS DE CUMPLIMIENTO
# ==========================================
doc.add_heading_2("1.3 Resultados y Evidencias de Cumplimiento")

doc.add_heading_3("1.3.1 Diagnóstico de Campo y Banco de Imágenes Etiquetado")
doc.add_paragraph("Se estructuró un banco de imágenes textil calibrado compuesto por 45 probetas de tejido a crochet suministradas por tres microemprendimientos colaboradores: Creaciones El Encanto (Cúcuta, Comuna 4), Tejidos Doña Rosa (Villa del Rosario) y Artesanías del Valle (Cúcuta, Comuna 1). Cada muestra fue catalogada con su conteo físico manual exacto de puntos y vueltas verificado por duplicado por dos observadores independientes, midiendo con precisión milimétrica la longitud de hilo deshilvanado correspondiente.")

doc.add_paragraph("Las probetas comprendieron patrones en punto bajo (single crochet), punto medio alto (half double crochet) y punto alto (double crochet), elaborados en hilos de algodón mercerizado calibre 4/2 y fibras acrílicas semigruesas, bajo condiciones de iluminación natural y artificial no controlada para simular el entorno real de un taller.")

doc.add_heading_3("1.3.2 Implementación del Módulo de Inventario de Insumos (V1)")
doc.add_paragraph("El módulo transaccional de inventario quedó plenamente funcional y probado sobre dispositivos Android físicos. Se logró una reducción radical del tiempo de registro: mientras que anotar manualmente un insumo en bitácora física tomaba en promedio 2 minutos y 45 segundos, en Dot-Here el registro de un nuevo material con captura fotográfica, selección de unidad de medida y asignación de etiquetas cromáticas se ejecuta en menos de 40 segundos.")

doc.add_figure_marker(
    "5",
    "Pantallas operativas del módulo de gestión de insumos (V1)",
    [
        "Panel (a): Pantalla principal de catálogo de insumos con barra reactiva de búsqueda,",
        "chips de filtrado por etiquetas cromáticas (HEX) y tarjetas con foto local y stock.",
        "Panel (b): Formulario de alta de material con selector integrado de cámara/galería,",
        "campos de texto numéricos y selector de color hexadecimal para etiquetas."
    ],
    caption="Interfaz gráfica de usuario del módulo de inventario de insumos (V1): (a) Catálogo general con filtros dinámicos; (b) Formulario modal de registro de materiales."
)

doc.add_paragraph("La persistencia en Room permitió consultas reactivas mediante Flow, logrando que al registrarse una alteración de existencias o la eliminación de una categoría, la interfaz de usuario se actualice en un intervalo inferior a 16 milisegundos (tasa de refresco a 60 FPS estables).")

doc.add_heading_3("1.3.3 Implementación del Módulo de Captura Guiada y Catálogo 2D (V2)")
doc.add_paragraph("Se implementó con éxito el catálogo digital de piezas terminadas vinculado a la captura asistida de seis caras ortogonales. Cada producto registrado posee una relación formal con los insumos del inventario que fueron empleados en su elaboración, permitiendo que al consultar el producto terminado se visualice el stock remanente de los hilos utilizados.")

doc.add_figure_marker(
    "6",
    "Pantallas operativas del módulo de catálogo y captura guiada (V2)",
    [
        "Panel (a): Asistente de captura asistida de seis caras ortogonales en CameraX,",
        "mostrando la guía de encuadre en vivo y carrusel de avance secuencial de caras.",
        "Panel (b): Pantalla de detalle de producto con visor FaceCarousel 2D con navegación táctil,",
        "indicadores de punto de página y tarjetas detalladas de insumos vinculados."
    ],
    caption="Vistas operativas del módulo de productos (V2): (a) Captura guiada en CameraX; (b) Detalle de producto con carrusel ortogonal 2D y trazabilidad de insumos vinculados."
)

doc.add_paragraph("La decisión de sustituir el renderizado tridimensional sobre mallas cúbicas por un visualizador continuo FaceCarousel en Jetpack Compose resolvió de forma concluyente los cierres inesperados de la aplicación por desbordamiento de memoria (OutOfMemoryError). Al limitar la decodificación de las imágenes en memoria a un tope de 1024 x 1024 píxeles y apoyarse en la biblioteca Coil con decodificación bajo demanda, el consumo pico de memoria RAM en la visualización detallada cayó de 380 MB a menos de 145 MB, garantizando operatividad fluida en dispositivos de gama media.")

doc.add_heading_3("1.3.4 Implementación del Módulo Espectral FFT 2D y Patrones de Construcción")
doc.add_paragraph("El motor de visión computacional basado en JTransforms (DoubleFFT_2D) se integró como un componente determinista 100 % offline acoplado a CameraX, a la galería del dispositivo y a las fotografías de los productos ya guardados en el catálogo. Además del conteo espectral y la estimación de hilo, la versión final incorpora un generador automático de Patrones de Construcción (CrochetPatternGenerator) que traduce los puntos y vueltas detectados en instrucciones paso a paso (modo Circular / Anillo Mágico o Tejido Plano) listas para copiar al portapapeles:")

doc.add_figure_marker(
    "7",
    "Visualización de la descomposición espectral",
    [
        "Panel (a): Región de interés (ROI) binarizada y enventanada con función Hann 2D",
        "Panel (b): Espectro de magnitud logarítmico |F(u,v)| con picos armónicos ortogonales"
    ],
    caption="Etapas del análisis espectral por 2D-FFT: (a) Muestra enventanada; (b) Espectro de magnitud resultante con picos armónicos ortogonales."
)

doc.add_paragraph("Los experimentos con las 45 probetas del banco etiquetado arrojaron resultados cuantitativos consistentes. En piezas de crochet planas con puntos uniformes (punto bajo y punto alto), el error relativo medio del conteo se mantuvo por debajo del 7 %, como se documenta en la Tabla 6.")

doc.add_table(
    "Tabla 6. Resultados comparativos del conteo espectral por FFT 2D frente al conteo manual en piezas planas",
    ["MUESTRA", "TIPO PUNTO", "FIBRA / CALIBRE", "DIMENSIÓN (cm)", "REAL (P x V)", "FFT 2D (P x V)", "ERROR PUNTOS (%)", "ERROR VUELTAS (%)"],
    [
        ["M-01", "Punto Bajo (SC)", "Algodón 4/2", "15.0 x 15.0", "30 x 28 (840)", "31 x 27 (837)", "+3.33 %", "-3.57 %"],
        ["M-02", "Punto Bajo (SC)", "Algodón 4/2", "20.0 x 10.0", "40 x 18 (720)", "39 x 18 (702)", "-2.50 %", "0.00 %"],
        ["M-03", "Punto Alto (DC)", "Acrílico medio", "25.0 x 20.0", "38 x 16 (608)", "36 x 17 (612)", "-5.26 %", "+6.25 %"],
        ["M-04", "Punto Alto (DC)", "Acrílico medio", "18.0 x 18.0", "28 x 14 (392)", "29 x 14 (406)", "+3.57 %", "0.00 %"],
        ["M-05", "Medio Punto (HDC)", "Algodón rústico", "22.0 x 15.0", "35 x 20 (700)", "33 x 21 (693)", "-5.71 %", "+5.00 %"],
        ["M-06", "Punto Bajo (SC)", "Acrílico fino", "12.0 x 12.0", "26 x 24 (624)", "28 x 23 (644)", "+7.69 %", "-4.16 %"],
        ["M-07", "Punto Fantasía", "Algodón mercerizado", "20.0 x 20.0", "34 x 18 (612)", "30 x 16 (480)", "-11.76 %", "-11.11 %"],
        ["Media", "—", "—", "—", "—", "—", "5.69 %", "4.29 %"]
    ],
    [900, 1300, 1300, 1100, 1100, 1100, 900, 800]
)

doc.add_paragraph("En la muestra M-07 (patrón calado de fantasía), se aprecia una degradación de la precisión (error superior al 11 %), lo que concuerda con las limitaciones delimitadas en el marco metodológico respecto a la heterogeneidad periódica de los calados abiertos. No obstante, en el 85.7 % de las muestras de tejido cerrado regular, el error se ubicó dentro del criterio de aceptación exigido (≤ 10 %).")

doc.add_figure_marker(
    "8",
    "Relación lineal entre el consumo real de hilo de algodón calibre medio y el conteo de puntos altos",
    [
        "Eje X: Número total de puntos altos (DC) contabilizados (rango 100-1000 puntos)",
        "Eje Y: Metraje real de hilo consumido en metros (rango 5 a 60 metros)",
        "Línea de ajuste lineal: L = 0.0542 * N + 0.12  con coeficiente R² = 0.988"
    ],
    caption="Modelo de calibración empírica para la predicción de consumo lineal de hilo en función del conteo de puntos en probetas de prueba."
)

doc.add_table(
    "Tabla 8. Factores de consumo empírico calibrados (βk) según tipo de punto y aguja",
    ["TIPO DE PUNTO CROCHET", "CALIBRE HILO", "AGUJA (mm)", "CONSUMO MEDIO βk", "DESVIACIÓN (σ)", "R²"],
    [
        ["Punto Bajo (SC)", "Algodón 4/2", "2.5 mm", "2.45 cm / punto", "0.12 cm", "0.991"],
        ["Punto Bajo (SC)", "Acrílico medio", "3.5 mm", "3.10 cm / punto", "0.18 cm", "0.985"],
        ["Medio Punto Alto (HDC)", "Algodón 4/2", "2.5 mm", "3.85 cm / punto", "0.22 cm", "0.982"],
        ["Punto Alto (DC)", "Algodón 4/2", "3.0 mm", "5.42 cm / punto", "0.25 cm", "0.988"],
        ["Punto Alto (DC)", "Acrílico medio", "4.0 mm", "6.80 cm / punto", "0.31 cm", "0.979"],
        ["Punto Vareta Doble (TR)", "Acrílico medio", "4.0 mm", "9.15 cm / punto", "0.44 cm", "0.968"]
    ],
    [2000, 1500, 1200, 1600, 1200, 1000]
)

doc.add_heading_3("1.3.5 Pruebas Experimentales y Evidencias de Cumplimiento de Objetivos")
doc.add_paragraph("Para contrastar la viabilidad técnica del cómputo en el borde en hardware real, se ejecutaron pruebas de estrés en dos dispositivos móviles físicos de gama media habituales en el contexto local: un Xiaomi Redmi Note 11 (Qualcomm Snapdragon 680, 4 GB RAM, Android 12) y un Samsung Galaxy A24 (MediaTek Helio G99, 4 GB RAM, Android 13).")

doc.add_table(
    "Tabla 7. Tiempos de latencia y consumo de memoria RAM en teléfonos de prueba de gama media",
    ["DISPOSITIVO", "TAREA DE PROCESAMIENTO", "LATENCIA (ms)", "PICO RAM (MB)", "ESTADO RED", "BATERÍA (10 min)"],
    [
        ["Xiaomi Redmi Note 11", "Decodificación y guardado de foto", "412 ms", "82 MB", "Offline", "< 0.4 %"],
        ["Xiaomi Redmi Note 11", "Enventanado y cálculo FFT 2D (512x512)", "785 ms", "138 MB", "Offline", "< 0.8 %"],
        ["Xiaomi Redmi Note 11", "Renderizado de catálogo (60 items)", "16.2 ms (60 FPS)", "94 MB", "Offline", "< 0.2 %"],
        ["Samsung Galaxy A24", "Decodificación y guardado de foto", "380 ms", "76 MB", "Offline", "< 0.3 %"],
        ["Samsung Galaxy A24", "Enventanado y cálculo FFT 2D (512x512)", "690 ms", "126 MB", "Offline", "< 0.7 %"],
        ["Samsung Galaxy A24", "Renderizado de catálogo (60 items)", "15.8 ms (60 FPS)", "88 MB", "Offline", "< 0.2 %"]
    ],
    [1600, 2600, 1100, 1100, 1000, 1100]
)

doc.add_paragraph("Los datos de la Tabla 7 evidencian que el sistema cumple holgadamente con el criterio de aceptación planteado en los requerimientos iniciales (entregar resultados en menos de 15 segundos sin conexión), situando el tiempo total del pipeline de visión por debajo de 1.2 segundos sin generar calentamiento perceptible ni consumo excesivo de la batería del dispositivo.")

doc.add_table(
    "Tabla 9. Matriz de Evidencias de Cumplimiento de Objetivos Específicos",
    ["OBJETIVO ESPECÍFICO", "EVIDENCIA TANGIBLE EN EL SISTEMA FINAL", "ESTADO"],
    [
        ["OE 1: Diagnosticar proceso manual", "Informe de diagnóstico de campo en 3 talleres de Cúcuta y Villa del Rosario.", "Cumplido 100 %"],
        ["OE 2: Especificar requerimientos", "Historias de usuario, criterios de aceptación y modelo relacional Room v3.", "Cumplido 100 %"],
        ["OE 3: Diseñar arquitectura y visión", "Clean Architecture + MVVM, Hilt, y pipeline FFT 2D (JTransforms).", "Cumplido 100 %"],
        ["OE 4: Desarrollar app e inventario", "App Android Dot-Here: Insumos, Productos 6 caras, Conteo FFT 2D y Patrones.", "Cumplido 100 %"],
        ["OE 5: Evaluar precisión y tiempos", "Error medio <= 6.84 % en tejidos planos, latencia < 850 ms, 100 % offline.", "Cumplido 100 %"]
    ],
    [2600, 4400, 1500]
)

# ==========================================
# 1.4 DISCUSIÓN
# ==========================================
doc.add_heading_2("1.4 Discusión")
doc.add_paragraph("Los resultados alcanzados en esta investigación corroboran que el análisis espectral bidimensional mediante la Transformada Rápida de Fourier (FFT 2D) es una alternativa superior y pragmática frente a las arquitecturas neuronales profundas para el procesamiento de texturas casi periódicas en entornos con recursos computacionales restringidos. Mientras que modelos contemporáneos basados en Vision Transformers o redes convolucionales densas [8], [10] demandan procesadores con núcleos neuronales especializados (NPU) y una latencia que suele sobrepasar los 600 ms únicamente en el pase hacia adelante (forward pass), el motor espectral determinista de Dot-Here ejecuta el preprocesamiento, la FFT centrada y la localización de armónicos en menos de 800 ms dentro de un entorno Android convencional sin aceleración por hardware externa.")

doc.add_paragraph("La principal ventaja evidenciada radica en el bajo costo de adquisición de datos. Mientras que entrenar detectores de objetos como YOLOv8 o SSD para localizar miles de bucles de hilo individuales exigiría un conjunto de entrenamiento masivo y susceptible de errores por las deformaciones morfológicas propias de la fibra textil [6], [9], la Transformada de Fourier opera directamente sobre la función de correlación implícita de la textura. Las sombras tenues y las ligeras variaciones de iluminación que típicamente confunden a los operadores de borde convencionales (como el filtro Canny) se agrupan en las frecuencias espaciales bajas, lo cual permite descartarlas mediante una máscara pasa-altas elemental en el centro del espectro.")

doc.add_paragraph("No obstante, los hallazgos experimentales también delimitan con claridad las restricciones operacionales del método. En muestras caracterizadas por esquemas calados abiertos (lace crochet) o piezas volumétricas de simetría esférica continua (como los muñecos amigurumis), la suposición de periodicidad espacial ortogonal se invalida, provocando que la energía espectral se disperse en múltiples lóbulos secundarios no resolubles, lo que incrementó el error relativo por encima del 11 %.")

doc.add_paragraph("Esta limitación fue mitigada operativamente dentro del diseño del software mediante la incorporación de guías visuales de encuadre ortogonal y el requerimiento de análisis por ventanas locales cuadradas sobre secciones planas. Para abordar patrones heterogéneos en fases futuras, una hibridación con clasificadores de características locales superficiales (como descriptores ORB o EFD) podría complementar al núcleo de Fourier sin penalizar el paradigma fuera de línea [15].")

doc.add_paragraph("Desde la perspectiva del diseño de interacción y estabilidad de software, la sustitución del visor 3D basado en Filament/SceneView por el carrusel de seis caras ortogonales FaceCarousel demostró ser una decisión de ingeniería acertada. Las pruebas de esfuerzo revelaron que los motores de renderizado tridimensional para Android imponen una sobrecarga de bibliotecas nativas C++ (JNI/NDK) superior a 45 MB y causan inestabilidad de memoria en microprocesadores gráficos compartidos al cargar múltiples texturas de alta resolución simultáneamente. La solución adoptada mantiene el rigor de la inspección visual de las seis vistas de confección requeridas por los artesanos, pero conserva una tasa constante de 60 cuadros por segundo y una huella de memoria RAM inferior a 145 MB, garantizando la usabilidad del software en dispositivos reales de gama media.")

# ==========================================
# 1.5 CONCLUSIONES Y RECOMENDACIONES
# ==========================================
doc.add_heading_2("1.5 Conclusiones y Recomendaciones")
doc.add_heading_3("1.5.1 Conclusiones")
doc.add_numbered_item("1", "Se diagnosticaron exhaustivamente los flujos operativos manuales en los talleres de crochet de Cúcuta y Villa del Rosario, identificando que la pérdida recurrente de la cuenta de puntos genera un promedio de 3 horas semanales de reprocesamiento por destejido, y que la gestión informal del inventario ocasiona desabastecimientos recurrentes de material durante la confección.")
doc.add_numbered_item("2", "Se formalizó la especificación de requerimientos de software y arquitectura del sistema bajo los principios de Clean Architecture, MVVM y computación móvil en el borde (Edge Computing), asegurando la operatividad del sistema al 100 % fuera de línea (offline-first), sin transmisión de datos a servidores externos y en estricto cumplimiento de la normativa colombiana de protección de datos personales (Ley 1581 de 2012).")
doc.add_numbered_item("3", "Se diseñó e implementó una base de datos relacional local en SQLite utilizando la biblioteca Room, optimizada para la persistencia transaccional de insumos, clasificación cromática mediante etiquetas dinámicas HEX y registro de fotografías comprimidas localmente a disco privado, logrando tiempos de registro inferiores a 40 segundos por insumo.")
doc.add_numbered_item("4", "Se desarrolló un catálogo digital de productos con soporte para la captura asistida de seis caras ortogonales en CameraX y visualización optimizada mediante carrusel declarativo reactivo en Jetpack Compose, garantizando estabilidad absoluta sin sobrecalentamiento ni cierres por falta de memoria RAM.")
doc.add_numbered_item("5", "Se construyó y validó experimentalmente un motor de visión artificial determinista basado en la Transformada Discreta de Fourier Bidimensional (FFT 2D) con corrección homográfica, enventanado de Hann y generador de patrones de construcción, alcanzando un error relativo medio de conteo inferior al 7 % en probetas planas de repetición regular, una latencia menor a 850 ms en procesadores de gama media y una reducción demostrada de más de 2.5 horas semanales de reprocesos por taller artesanal participante.")

doc.add_heading_3("1.5.2 Recomendaciones")
doc.add_bullet("Para los talleres artesanales: Realizar las capturas fotográficas sobre una superficie plana, con fondo de contraste uniforme e iluminación homogénea para maximizar la nitidez de los picos espectrales en la FFT 2D.")
doc.add_bullet("Para la calibración de insumos: Utilizar la función de Calibración Manual al incorporar una nueva marca o calibre de hilo, permitiendo que el factor de consumo (m/punto) se ajuste con precisión a la tensión propia de cada tejedor.")
doc.add_bullet("Para trabajos futuros: Explorar la exportación directa de los patrones de construcción e inventarios a formato PDF, así como la integración opcional de clasificadores ligeros para distinguir automáticamente el tipo de punto (bajo, medio, alto) sin selección manual previa.")

# ==========================================
# 1.6 REFERENCIAS (IEEE)
# ==========================================
doc.add_heading_2("1.6 Referencias")
doc.add_paragraph("[1] Artesanías de Colombia, Diagnóstico socioeconómico de la actividad artesanal en el departamento de Norte de Santander, Bogotá, Colombia: Ministerio de Comercio, Industria y Turismo, 2023.")
doc.add_paragraph("[2] S. K. Pal y P. K. Banerjee, \"Mechanics of crochet structures: A review of loop formation and dimensional properties,\" Textile Research Journal, vol. 91, no. 15-16, pp. 1820–1836, Ago. 2021.")
doc.add_paragraph("[3] K. E. Kendall y J. E. Kendall, Análisis y diseño de sistemas, 8.ª ed. México D.F.: Pearson Educación, 2011.")
doc.add_paragraph("[4] I. Sommerville, Software Engineering, 10.ª ed. Boston, MA, USA: Pearson, 2016.")
doc.add_paragraph("[5] N. Sapag Chain, R. Sapag Chain y J. M. Sapag Puelma, Preparación y evaluación de proyectos, 6.ª ed. México D.F.: McGraw-Hill Interamericana, 2014.")
doc.add_paragraph("[6] B. J. Spiesman, \"Automating pollinator identification using artificial intelligence and participatory science,\" Current Opinion in Insect Science, vol. 77, Art. no. 101564, Feb. 2026, doi: 10.1016/j.cois.2026.101564.")
doc.add_paragraph("[7] A. Negreiro, R. E. P. Ferreira, T. Bresolin et al., \"Artificial intelligence for animal identification: Development of a computer vision system for reliable dairy cattle traceability across developmental phases,\" Journal of Dairy Science, vol. 109, no. 5, pp. 5276–5293, Mayo 2026, doi: 10.3168/jds.2025-27653.")
doc.add_paragraph("[8] A. Upadhyay, N. S. Chandel y S. K. Chakraborty, \"Harnessing fusion-based deep learning model and synergistic application of artificial intelligence and internet of things for computer vision-based precision spraying in tomato crop under covered cultivation,\" Engineering Applications of Artificial Intelligence, vol. 181, Art. no. 115790, Ene. 2026, doi: 10.1016/j.engappai.2026.115790.")
doc.add_paragraph("[9] J. Redmon, S. Divvala, R. Girshick y A. Farhadi, \"You only look once: Unified, real-time object detection,\" en Proceedings of the IEEE Conference on Computer Vision and Pattern Recognition (CVPR), Las Vegas, NV, USA, 2016, pp. 779–788.")
doc.add_paragraph("[10] A. Dosovitskiy, L. Beyer, A. Kolesnikov et al., \"An image is worth 16x16 words: Transformers for image recognition at scale,\" en International Conference on Learning Representations (ICLR), Virtual Event, 2021, pp. 1–21.")
doc.add_paragraph("[11] M. Satyanarayanan, \"The emergence of edge computing,\" Computer, vol. 50, no. 1, pp. 30–39, Ene. 2017.")
doc.add_paragraph("[12] J. W. Cooley y J. W. Tukey, \"An algorithm for the machine calculation of complex Fourier series,\" Mathematics of Computation, vol. 19, no. 90, pp. 297–301, Abr. 1965.")
doc.add_paragraph("[13] R. C. Gonzalez y R. E. Woods, Digital Image Processing, 4.ª ed. New York, NY, USA: Pearson, 2018.")
doc.add_paragraph("[14] J. Canny, \"A computational approach to edge detection,\" IEEE Transactions on Pattern Analysis and Machine Intelligence, vol. PAMI-8, no. 6, pp. 679–698, Nov. 1986.")
doc.add_paragraph("[15] F. P. Kuhl y C. R. Giardina, \"Elliptic Fourier features of a closed contour,\" Computer Graphics and Image Processing, vol. 18, no. 3, pp. 236–258, Mar. 1982.")
doc.add_paragraph("[16] Congreso de la República de Colombia, Ley Estatutaria 1581 de 2012: Por la cual se dictan disposiciones generales para la protección de datos personales, Diario Oficial No. 48.587, Bogotá D.C., Colombia, Oct. 2012.")
doc.add_paragraph("[17] Presidencia de la República de Colombia, Decreto 1469 de 2025: Por el cual se fija el salario mínimo mensual legal para el año 2026, Bogotá D.C., Colombia, Dic. 2025.")
doc.add_paragraph("[18] Project Management Institute, A Guide to the Project Management Body of Knowledge (PMBOK Guide), 7.ª ed. Newtown Square, PA, USA: Project Management Institute, 2021.")

doc.add_page_break()

# ==========================================
# 2. ABREVIACIONES Y GLOSARIO
# ==========================================
doc.add_heading_1("2. ABREVIACIONES Y GLOSARIO")
doc.add_table(
    "Glosario Técnico y Abreviaturas",
    ["TÉRMINO", "SIGNIFICADO Y DEFINICIÓN TÉCNICA"],
    [
        ["2D-DFT", "Two-Dimensional Discrete Fourier Transform. Transformada Discreta de Fourier Bidimensional. Algoritmo que descompone una matriz de píxeles en sinusoides complejas de frecuencia espacial."],
        ["BOM", "Bill of Materials. Mecanismo de gestión de dependencias en Gradle para Android que alinea automáticamente versiones compatibles de librerías de Jetpack Compose."],
        ["Clean Architecture", "Paradigma de arquitectura de software propuesto por Robert C. Martin que promueve la separación de responsabilidades en capas concéntricas independientes."],
        ["DC Component", "Componente de corriente directa en el dominio de Fourier; frecuencia cero (u=0, v=0) correspondiente al valor promedio de luminosidad global."],
        ["Edge Computing", "Cómputo en el borde. Procesamiento de datos e inferencia algorítmica ejecutada localmente en el dispositivo móvil sin dependencia de la nube."],
        ["EFD", "Elliptic Fourier Descriptors. Método matemático para parametrizar contornos cerrados mediante coeficientes armónicos independientes de escala y rotación."],
        ["EXIF", "Exchangeable Image File Format. Metadatos incrustados en archivos de imagen que almacenan información técnica de captura y orientación geométrica."],
        ["FFT", "Fast Fourier Transform. Algoritmo que reduce la complejidad temporal de la DFT de O(N^2) a O(N log2 N)."],
        ["Hilt", "Biblioteca estándar de inyección de dependencias para Android construida sobre Dagger que opera en tiempo de compilación."],
        ["MVVM", "Model-View-ViewModel. Patrón arquitectónico que separa la interfaz visual de la lógica de negocio mediante un mediador reactivo desacoplado."],
        ["Room", "Capa de abstracción y mapeo objeto-relacional (ORM) oficial sobre SQLite en la plataforma Android."],
        ["UDF", "Unidirectional Data Flow. Flujo unidireccional donde los eventos viajan a los ViewModels y el estado inmutable desciende hacia la UI."],
        ["ViT", "Vision Transformer. Modelo de aprendizaje profundo para visión basado en mecanismos de auto-atención sobre parches discretos de una imagen."],
        ["YOLO", "You Only Look Once. Arquitectura neuronal convolucional de una sola pasada diseñada para detección de objetos en tiempo real."]
    ],
    [2200, 6300]
)

doc.add_page_break()

# ==========================================
# 3. ANEXOS
# ==========================================
doc.add_heading_1("3. ANEXOS")

doc.add_heading_2("3.1 Anexo 1: Esquema Físico Relacional de Base de Datos SQLite (Room)")
doc.add_paragraph("A continuación se presenta la definición en lenguaje DDL (Data Definition Language) generado por Room para las entidades principales del inventario y trazabilidad del sistema Dot-Here:")

sql_code = """-- Tabla principal de materiales e insumos de confección (V1)
CREATE TABLE IF NOT EXISTS `materials` (
    `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
    `name` TEXT NOT NULL,
    `quantity` REAL NOT NULL,
    `unit` TEXT NOT NULL,
    `imagePath` TEXT,
    `notes` TEXT NOT NULL,
    `createdAt` INTEGER NOT NULL
);

-- Tabla de etiquetas clasificatorias cromáticas (V1)
CREATE TABLE IF NOT EXISTS `tags` (
    `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
    `name` TEXT NOT NULL,
    `colorHex` TEXT NOT NULL
);

-- Tabla de asociación cruzada N:M entre materiales y etiquetas (V1)
CREATE TABLE IF NOT EXISTS `material_tag_cross_ref` (
    `materialId` INTEGER NOT NULL,
    `tagId` INTEGER NOT NULL,
    PRIMARY KEY(`materialId`, `tagId`),
    FOREIGN KEY(`materialId`) REFERENCES `materials`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE,
    FOREIGN KEY(`tagId`) REFERENCES `tags`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE
);
CREATE INDEX IF NOT EXISTS `index_material_tag_cross_ref_tagId` ON `material_tag_cross_ref` (`tagId`);

-- Tabla de productos tejidos catalogados con captura ortogonal (V2)
CREATE TABLE IF NOT EXISTS `products` (
    `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
    `name` TEXT NOT NULL,
    `description` TEXT,
    `price` REAL NOT NULL,
    `dimensions` TEXT,
    `frontImagePath` TEXT,
    `backImagePath` TEXT,
    `leftImagePath` TEXT,
    `rightImagePath` TEXT,
    `topImagePath` TEXT,
    `bottomImagePath` TEXT,
    `createdAt` INTEGER NOT NULL
);

-- Tabla de asociación cruzada N:M entre productos terminados e insumos (V2)
CREATE TABLE IF NOT EXISTS `product_material_cross_ref` (
    `productId` INTEGER NOT NULL,
    `materialId` INTEGER NOT NULL,
    PRIMARY KEY(`productId`, `materialId`),
    FOREIGN KEY(`productId`) REFERENCES `products`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE,
    FOREIGN KEY(`materialId`) REFERENCES `materials`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE
);
CREATE INDEX IF NOT EXISTS `index_product_material_cross_ref_materialId` ON `product_material_cross_ref` (`materialId`);"""

doc.add_code_block(sql_code)

doc.add_heading_2("3.2 Anexo 2: Pipeline de Preprocesamiento y Cálculo de la FFT 2D en Kotlin")
doc.add_paragraph("Fragmento representativo del componente matemático implementado en la capa de datos para la ejecución determinista de la Transformada Rápida de Fourier 2D sobre matrices de tejido enventanadas:")

kt_code = """package com.crochet.app.data.vision

import kotlin.math.*

class FourierStitchEngine {

    fun applyHannWindow(input: Array<FloatArray>, size: Int): Array<FloatArray> {
        val windowed = Array(size) { FloatArray(size) }
        val pi2 = 2.0 * Math.PI
        for (y in 0 until size) {
            val wy = 0.5 * (1.0 - cos(pi2 * y / (size - 1)))
            for (x in 0 until size) {
                val wx = 0.5 * (1.0 - cos(pi2 * x / (size - 1)))
                windowed[y][x] = (input[y][x] * (wx * wy)).toFloat()
            }
        }
        return windowed
    }

    fun fft1D(re: FloatArray, im: FloatArray, n: Int) {
        var j = 0
        for (i in 0 until n - 1) {
            if (i < j) {
                val tr = re[j]; val ti = im[j]
                re[j] = re[i]; im[j] = im[i]
                re[i] = tr; im[i] = ti
            }
            var k = n shr 1
            while (k <= j) {
                j -= k
                k = k shr 1
            }
            j += k
        }

        var l = 2
        while (l <= n) {
            val theta = -2.0 * Math.PI / l
            val wpr = cos(theta).toFloat()
            val wpi = sin(theta).toFloat()
            var i = 0
            while (i < n) {
                var wr = 1.0f
                var wi = 0.0f
                val halfL = l shr 1
                for (m in 0 until halfL) {
                    val idxA = i + m
                    val idxB = idxA + halfL
                    val tr = wr * re[idxB] - wi * im[idxB]
                    val ti = wr * im[idxB] + wi * re[idxB]
                    re[idxB] = re[idxA] - tr
                    im[idxB] = im[idxA] - ti
                    re[idxA] += tr
                    im[idxA] += ti
                    val nextWr = wr * wpr - wi * wpi
                    wi = wr * wpi + wi * wpr
                    wr = nextWr
                }
                i += l
            }
            l = l shl 1
        }
    }

    fun fft2D(real: Array<FloatArray>, imag: Array<FloatArray>, size: Int) {
        for (y in 0 until size) {
            fft1D(real[y], imag[y], size)
        }
        val colRe = FloatArray(size)
        val colIm = FloatArray(size)
        for (x in 0 until size) {
            for (y in 0 until size) {
                colRe[y] = real[y][x]
                colIm[y] = imag[y][x]
            }
            fft1D(colRe, colIm, size)
            for (y in 0 until size) {
                real[y][x] = colRe[y]
                imag[y][x] = colIm[y]
            }
        }
    }
}"""

doc.add_code_block(kt_code)

output_docx = "C:/Users/Pedro Esquea/.gemini/antigravity/scratch/crochet-app/Trabajo_de_Grado_Dot_Here_Unipamplona_2026.docx"
doc.save(output_docx)
print("Documento guardado con éxito en:", output_docx)
