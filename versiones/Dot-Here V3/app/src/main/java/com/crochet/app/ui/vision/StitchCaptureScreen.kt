package com.crochet.app.ui.vision

import android.Manifest
import android.content.pm.PackageManager
import android.graphics.PointF
import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.camera.core.CameraSelector
import androidx.camera.core.ImageCapture
import androidx.camera.core.ImageCaptureException
import androidx.camera.core.Preview
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.view.PreviewView
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.CenterFocusWeak
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.PhotoLibrary
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.ViewInAr
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.ContextCompat
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.crochet.app.domain.model.Product
import com.crochet.app.domain.model.ProductFace
import com.crochet.app.domain.vision.YarnConsumptionEstimator
import java.io.File
import java.util.concurrent.Executors
import kotlin.math.hypot

/**
 * Pantalla de captura y delimitación del tejido plano para análisis espectral FFT 2D (V3).
 * Permite capturar mediante CameraX o galería, muestra guía de buenas prácticas y ofrece
 * un lienzo Canvas con 4 nodos arrastrables para corregir la perspectiva homográfica.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StitchCaptureScreen(
    viewModel: VisionViewModel,
    onNavigateToResult: () -> Unit,
    onNavigateBack: (() -> Unit)? = null,
    showTopBar: Boolean = true,
    initialImagePath: String? = null
) {
    val uiState by viewModel.uiState.collectAsState()
    val context = LocalContext.current

    var isCameraOpen by remember { mutableStateOf(false) }
    var showProductPickerDialog by remember { mutableStateOf(false) }

    LaunchedEffect(initialImagePath) {
        if (!initialImagePath.isNullOrBlank()) {
            viewModel.onImageFromPath(initialImagePath)
        }
    }

    if (showProductPickerDialog) {
        ProductFacePickerDialog(
            products = uiState.savedProducts,
            onDismiss = { showProductPickerDialog = false },
            onFaceSelected = { imagePath ->
                showProductPickerDialog = false
                viewModel.onImageFromPath(imagePath)
            }
        )
    }

    var hasCameraPermission by remember {
        mutableStateOf(
            ContextCompat.checkSelfPermission(context, Manifest.permission.CAMERA) ==
                PackageManager.PERMISSION_GRANTED
        )
    }

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        hasCameraPermission = granted
        if (granted) {
            isCameraOpen = true
        } else {
            Toast.makeText(
                context,
                "Permiso de cámara denegado. Puedes elegir una foto de tu galería.",
                Toast.LENGTH_LONG
            ).show()
        }
    }

    val galleryLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        uri?.let {
            isCameraOpen = false
            viewModel.onImageSelected(it)
        }
    }

    var systemCameraTempUri by rememberSaveable { mutableStateOf<String?>(null) }
    val systemCameraLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicture()
    ) { success ->
        if (success && systemCameraTempUri != null) {
            isCameraOpen = false
            viewModel.onImageSelected(Uri.parse(systemCameraTempUri))
        }
    }

    val content: @Composable (PaddingValues) -> Unit = { paddingValues ->
        if (isCameraOpen) {
            CameraXCaptureOverlay(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                hasPermission = hasCameraPermission,
                onImageCaptured = { uri ->
                    isCameraOpen = false
                    viewModel.onImageSelected(uri)
                },
                onFallbackSystemCamera = {
                    val uri = viewModel.createCameraUri()
                    systemCameraTempUri = uri.toString()
                    systemCameraLauncher.launch(uri)
                },
                onOpenGallery = { galleryLauncher.launch("image/*") },
                onClose = { isCameraOpen = false }
            )
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Banner instructivo permanente
                Surface(
                    color = MaterialTheme.colorScheme.secondaryContainer,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Info,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                        Text(
                            text = "Enfoca de frente un tejido plano de patrón regular con buena luz",
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Medium,
                            color = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                    }
                }

                // Selector de tipo de punto para estimación de consumo de hilo
                Text(
                    text = "Tipo de punto del tejido:",
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.SemiBold
                )
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    items(YarnConsumptionEstimator.DEFAULT_STITCH_TYPES) { stitchType ->
                        val selected = uiState.selectedStitchType == stitchType && uiState.selectedSignature == null
                        FilterChip(
                            selected = selected,
                            onClick = {
                                viewModel.onSignatureSelected(null)
                                viewModel.onStitchTypeSelected(stitchType)
                            },
                            label = { Text(stitchType) }
                        )
                    }
                }

                // Selector opcional de firma calibrada previamente
                if (uiState.spectralSignatures.isNotEmpty()) {
                    Text(
                        text = "O usar firma calibrada:",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        items(uiState.spectralSignatures, key = { it.id }) { sig ->
                            val isSelected = uiState.selectedSignature?.id == sig.id
                            FilterChip(
                                selected = isSelected,
                                onClick = {
                                    viewModel.onSignatureSelected(if (isSelected) null else sig)
                                },
                                label = {
                                    Text("${sig.modelName} (${String.format("%.3f", sig.yarnMetersPerStitch)} m/pto)")
                                }
                            )
                        }
                    }
                }

                // Zona principal: Imagen con 4 nodos arrastrables o botones iniciales de captura
                if (uiState.selectedImagePath != null) {
                    Text(
                        text = "Arrastra las 4 esquinas para enmarcar solo la zona del tejido:",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 240.dp, max = 380.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .background(Color(0xFF1A1614)),
                        contentAlignment = Alignment.Center
                    ) {
                        DraggableCornerImageEditor(
                            imagePath = uiState.selectedImagePath!!,
                            aspectRatio = uiState.imageAspectRatio,
                            corners = uiState.corners,
                            onCornerMoved = { idx, pt -> viewModel.updateCorner(idx, pt) }
                        )
                    }

                    // Controles secundarios sobre el encuadre
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        TextButton(onClick = { viewModel.resetCorners() }) {
                            Icon(Icons.Default.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Reiniciar esquinas")
                        }
                        TextButton(onClick = { viewModel.clearSelectedImage() }) {
                            Icon(Icons.Default.CameraAlt, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Cambiar foto")
                        }
                    }

                    uiState.analysisError?.let { errorMsg ->
                        Surface(
                            color = MaterialTheme.colorScheme.errorContainer,
                            shape = RoundedCornerShape(8.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = errorMsg,
                                color = MaterialTheme.colorScheme.onErrorContainer,
                                style = MaterialTheme.typography.bodySmall,
                                modifier = Modifier.padding(12.dp)
                            )
                        }
                    }

                    // Botón principal de análisis FFT 2D
                    Button(
                        onClick = { viewModel.analyzeSelectedTissue(onSuccess = onNavigateToResult) },
                        enabled = !uiState.isAnalyzing,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(54.dp),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        if (uiState.isAnalyzing) {
                            CircularProgressIndicator(
                                color = MaterialTheme.colorScheme.onPrimary,
                                strokeWidth = 2.5.dp,
                                modifier = Modifier.size(22.dp)
                            )
                            Spacer(modifier = Modifier.width(12.dp))
                            Text("Calculando FFT 2D en el dispositivo...")
                        } else {
                            Icon(Icons.Default.AutoAwesome, contentDescription = null)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Analizar Tejido",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                } else {
                    // Estado inicial: opciones de Cámara o Galería
                    Card(
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
                        ),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.CenterFocusWeak,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(64.dp)
                            )
                            Text(
                                text = "Conteo Automático por Visión Espectral (FFT 2D)",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                textAlign = TextAlign.Center
                            )
                            Text(
                                text = "Toma una fotografía frontal o selecciona una muestra de tejido plano regular para estimar puntos, vueltas y consumo de hilo 100 % sin conexión.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                textAlign = TextAlign.Center
                            )

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Button(
                                    onClick = {
                                        if (hasCameraPermission) {
                                            isCameraOpen = true
                                        } else {
                                            permissionLauncher.launch(Manifest.permission.CAMERA)
                                        }
                                    },
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(50.dp),
                                    shape = RoundedCornerShape(12.dp)
                                ) {
                                    Icon(Icons.Default.CameraAlt, contentDescription = null)
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text("Cámara")
                                }

                                OutlinedButton(
                                    onClick = { galleryLauncher.launch("image/*") },
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(50.dp),
                                    shape = RoundedCornerShape(12.dp)
                                ) {
                                    Icon(Icons.Default.PhotoLibrary, contentDescription = null)
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text("Galería")
                                }
                            }

                            if (uiState.savedProducts.isNotEmpty()) {
                                FilledTonalButton(
                                    onClick = { showProductPickerDialog = true },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(48.dp),
                                    shape = RoundedCornerShape(12.dp)
                                ) {
                                    Icon(Icons.Default.ViewInAr, contentDescription = null)
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text("Elegir de Productos Guardados (${uiState.savedProducts.size})")
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    if (showTopBar) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("Contar Puntos (IA)", fontWeight = FontWeight.Bold) },
                    navigationIcon = {
                        if (onNavigateBack != null) {
                            IconButton(onClick = onNavigateBack) {
                                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Regresar")
                            }
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.primary,
                        titleContentColor = MaterialTheme.colorScheme.onPrimary,
                        navigationIconContentColor = MaterialTheme.colorScheme.onPrimary
                    )
                )
            },
            content = content
        )
    } else {
        content(PaddingValues(0.dp))
    }
}

/**
 * Lienzo interactivo con relación de aspecto exacta de la imagen y 4 nodos arrastrables
 * que representan las esquinas de la transformación homográfica.
 */
@Composable
private fun DraggableCornerImageEditor(
    imagePath: String,
    aspectRatio: Float,
    corners: List<PointF>,
    onCornerMoved: (Int, PointF) -> Unit
) {
    val context = LocalContext.current
    val density = LocalDensity.current
    val touchRadiusPx = with(density) { 42.dp.toPx() }
    val handleRadiusPx = with(density) { 12.dp.toPx() }

    val latestCorners by rememberUpdatedState(corners)
    var canvasSize by remember { mutableStateOf(IntSize.Zero) }
    var draggingCornerIndex by remember { mutableIntStateOf(-1) }
    val cornerPositions = remember { mutableStateListOf<PointF>() }

    // Sincronizar copia local para interpolación fluida durante arrastre
    LaunchedEffect(corners) {
        if (draggingCornerIndex == -1) {
            cornerPositions.clear()
            cornerPositions.addAll(corners)
        }
    }

    val primaryColor = MaterialTheme.colorScheme.primary

    Box(
        modifier = Modifier
            .aspectRatio(aspectRatio.coerceIn(0.45f, 2.2f))
            .fillMaxSize()
            .onSizeChanged { canvasSize = it }
    ) {
        AsyncImage(
            model = ImageRequest.Builder(context)
                .data(File(imagePath))
                .size(1024, 1024)
                .crossfade(true)
                .build(),
            contentDescription = "Tejido a analizar",
            contentScale = ContentScale.FillBounds,
            modifier = Modifier.fillMaxSize()
        )

        Canvas(
            modifier = Modifier
                .fillMaxSize()
                .pointerInput(canvasSize) {
                    if (canvasSize.width == 0 || canvasSize.height == 0) return@pointerInput
                    detectDragGestures(
                        onDragStart = { startOffset ->
                            val w = canvasSize.width.toFloat()
                            val h = canvasSize.height.toFloat()
                            var bestIdx = -1
                            var minDist = Float.MAX_VALUE
                            latestCorners.forEachIndexed { idx, pt ->
                                val px = pt.x * w
                                val py = pt.y * h
                                val dist = hypot(startOffset.x - px, startOffset.y - py)
                                if (dist < touchRadiusPx && dist < minDist) {
                                    minDist = dist
                                    bestIdx = idx
                                }
                            }
                            draggingCornerIndex = bestIdx
                        },
                        onDragEnd = { draggingCornerIndex = -1 },
                        onDragCancel = { draggingCornerIndex = -1 },
                        onDrag = { change, dragAmount ->
                            val idx = draggingCornerIndex
                            if (idx in 0..3) {
                                change.consume()
                                val w = canvasSize.width.toFloat()
                                val h = canvasSize.height.toFloat()
                                val current = latestCorners[idx]
                                val newNormX = (current.x + dragAmount.x / w).coerceIn(0.02f, 0.98f)
                                val newNormY = (current.y + dragAmount.y / h).coerceIn(0.02f, 0.98f)
                                onCornerMoved(idx, PointF(newNormX, newNormY))
                            }
                        }
                    )
                }
        ) {
            if (corners.size != 4) return@Canvas
            val w = size.width
            val h = size.height

            val pts = corners.map { Offset(it.x * w, it.y * h) }

            // Contorno del polígono homográfico
            val quadPath = Path().apply {
                moveTo(pts[0].x, pts[0].y)
                lineTo(pts[1].x, pts[1].y)
                lineTo(pts[2].x, pts[2].y)
                lineTo(pts[3].x, pts[3].y)
                close()
            }

            drawPath(
                path = quadPath,
                color = primaryColor.copy(alpha = 0.14f)
            )
            drawPath(
                path = quadPath,
                color = Color.White,
                style = Stroke(width = 3.dp.toPx())
            )
            drawPath(
                path = quadPath,
                color = primaryColor,
                style = Stroke(
                    width = 2.dp.toPx(),
                    pathEffect = PathEffect.dashPathEffect(floatArrayOf(14f, 8f), 0f)
                )
            )

            // Líneas internas de guía (tercios) para alinear filas y columnas del crochet
            for (t in listOf(0.33f, 0.66f)) {
                val topPt = Offset(
                    pts[0].x + (pts[1].x - pts[0].x) * t,
                    pts[0].y + (pts[1].y - pts[0].y) * t
                )
                val botPt = Offset(
                    pts[3].x + (pts[2].x - pts[3].x) * t,
                    pts[3].y + (pts[2].y - pts[3].y) * t
                )
                drawLine(Color.White.copy(alpha = 0.45f), topPt, botPt, strokeWidth = 1.dp.toPx())

                val leftPt = Offset(
                    pts[0].x + (pts[3].x - pts[0].x) * t,
                    pts[0].y + (pts[3].y - pts[0].y) * t
                )
                val rightPt = Offset(
                    pts[1].x + (pts[2].x - pts[1].x) * t,
                    pts[1].y + (pts[2].y - pts[1].y) * t
                )
                drawLine(Color.White.copy(alpha = 0.45f), leftPt, rightPt, strokeWidth = 1.dp.toPx())
            }

            // 4 nodos arrastrables en las esquinas
            pts.forEach { pt ->
                drawCircle(
                    color = Color.White,
                    radius = handleRadiusPx,
                    center = pt
                )
                drawCircle(
                    color = primaryColor,
                    radius = handleRadiusPx * 0.72f,
                    center = pt
                )
            }
        }
    }
}

/**
 * Superposición de CameraX en vivo con guía de encuadre frontal y respaldo al launcher del sistema.
 */
@Composable
private fun CameraXCaptureOverlay(
    modifier: Modifier = Modifier,
    hasPermission: Boolean,
    onImageCaptured: (Uri) -> Unit,
    onFallbackSystemCamera: () -> Unit,
    onOpenGallery: () -> Unit,
    onClose: () -> Unit
) {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    val cameraExecutor = remember { Executors.newSingleThreadExecutor() }
    val imageCapture = remember {
        ImageCapture.Builder()
            .setCaptureMode(ImageCapture.CAPTURE_MODE_MINIMIZE_LATENCY)
            .build()
    }

    DisposableEffect(Unit) {
        onDispose { cameraExecutor.shutdown() }
    }

    Box(modifier = modifier.background(Color.Black)) {
        if (hasPermission) {
            AndroidView(
                factory = { ctx ->
                    val previewView = PreviewView(ctx)
                    val cameraProviderFuture = ProcessCameraProvider.getInstance(ctx)
                    cameraProviderFuture.addListener({
                        val provider = cameraProviderFuture.get()
                        val preview = Preview.Builder().build().also {
                            it.setSurfaceProvider(previewView.surfaceProvider)
                        }
                        try {
                            provider.unbindAll()
                            provider.bindToLifecycle(
                                lifecycleOwner,
                                CameraSelector.DEFAULT_BACK_CAMERA,
                                preview,
                                imageCapture
                            )
                        } catch (e: Exception) {
                            e.printStackTrace()
                        }
                    }, ContextCompat.getMainExecutor(ctx))
                    previewView
                },
                modifier = Modifier.fillMaxSize()
            )
        }

        // Guía visual superior
        Surface(
            color = Color.Black.copy(alpha = 0.7f),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(16.dp)
                .fillMaxWidth()
        ) {
            Row(
                modifier = Modifier.padding(12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "Enfoca de frente un tejido plano de patrón regular con buena luz",
                    color = Color.White,
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.weight(1f)
                )
                IconButton(onClick = onClose) {
                    Icon(Icons.Default.Close, contentDescription = "Cerrar cámara", tint = Color.White)
                }
            }
        }

        // Controles inferiores de disparo
        Row(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .background(Color.Black.copy(alpha = 0.75f))
                .padding(vertical = 20.dp, horizontal = 32.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = onOpenGallery,
                modifier = Modifier
                    .size(48.dp)
                    .background(Color.White.copy(alpha = 0.2f), CircleShape)
            ) {
                Icon(Icons.Default.PhotoLibrary, contentDescription = "Galería", tint = Color.White)
            }

            Button(
                onClick = {
                    val tempFile = File(context.cacheDir, "vision_scan_${System.currentTimeMillis()}.jpg")
                    val outputOpts = ImageCapture.OutputFileOptions.Builder(tempFile).build()
                    imageCapture.takePicture(
                        outputOpts,
                        cameraExecutor,
                        object : ImageCapture.OnImageSavedCallback {
                            override fun onImageSaved(outputFileResults: ImageCapture.OutputFileResults) {
                                ContextCompat.getMainExecutor(context).execute {
                                    onImageCaptured(Uri.fromFile(tempFile))
                                }
                            }

                            override fun onError(exception: ImageCaptureException) {
                                ContextCompat.getMainExecutor(context).execute {
                                    onFallbackSystemCamera()
                                }
                            }
                        }
                    )
                },
                shape = CircleShape,
                modifier = Modifier.size(72.dp),
                contentPadding = PaddingValues(0.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.CameraAlt,
                    contentDescription = "Tomar foto",
                    modifier = Modifier.size(34.dp)
                )
            }

            IconButton(
                onClick = onClose,
                modifier = Modifier
                    .size(48.dp)
                    .background(Color.White.copy(alpha = 0.2f), CircleShape)
            ) {
                Icon(Icons.Default.Close, contentDescription = "Cancelar", tint = Color.White)
            }
        }
    }
}

/**
 * Diálogo modal para seleccionar una cara capturada de un producto ya guardado (V2)
 * y cargarla directamente en el análisis de visión artificial (V3).
 */
@Composable
private fun ProductFacePickerDialog(
    products: List<Product>,
    onDismiss: () -> Unit,
    onFaceSelected: (String) -> Unit
) {
    val context = LocalContext.current
    var selectedProduct by remember { mutableStateOf<Product?>(null) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = selectedProduct?.let { "Elige la cara de: ${it.name}" }
                    ?: "Seleccionar Producto Guardado",
                fontWeight = FontWeight.Bold
            )
        },
        text = {
            val activeProduct = selectedProduct
            if (activeProduct == null) {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(max = 320.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(products, key = { it.id }) { prod ->
                        val previewPath = prod.frontImagePath
                            ?: prod.backImagePath
                            ?: prod.leftImagePath
                            ?: prod.rightImagePath
                            ?: prod.topImagePath
                            ?: prod.bottomImagePath

                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    val availableFaces = ProductFace.entries.mapNotNull { face ->
                                        prod.getFaceImagePath(face)?.takeIf { it.isNotBlank() && File(it).exists() }
                                    }
                                    if (availableFaces.size == 1) {
                                        onFaceSelected(availableFaces.first())
                                    } else if (availableFaces.isNotEmpty()) {
                                        selectedProduct = prod
                                    }
                                }
                        ) {
                            Row(
                                modifier = Modifier.padding(10.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(48.dp)
                                        .clip(RoundedCornerShape(8.dp))
                                        .background(MaterialTheme.colorScheme.surface),
                                    contentAlignment = Alignment.Center
                                ) {
                                    if (!previewPath.isNullOrBlank()) {
                                        AsyncImage(
                                            model = ImageRequest.Builder(context)
                                                .data(File(previewPath))
                                                .size(128, 128)
                                                .build(),
                                            contentDescription = prod.name,
                                            contentScale = ContentScale.Crop,
                                            modifier = Modifier.fillMaxSize()
                                        )
                                    }
                                }
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(prod.name, fontWeight = FontWeight.Bold)
                                    Text(
                                        text = "${prod.capturedFacesCount}/6 caras disponibles",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                    }
                }
            } else {
                val faces = ProductFace.entries.mapNotNull { face ->
                    val path = activeProduct.getFaceImagePath(face)
                    if (!path.isNullOrBlank() && File(path).exists()) face to path else null
                }
                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(max = 320.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(faces, key = { it.first.name }) { (face, path) ->
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { onFaceSelected(path) }
                        ) {
                            Row(
                                modifier = Modifier.padding(10.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                AsyncImage(
                                    model = ImageRequest.Builder(context)
                                        .data(File(path))
                                        .size(128, 128)
                                        .build(),
                                    contentDescription = face.title,
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier
                                        .size(52.dp)
                                        .clip(RoundedCornerShape(8.dp))
                                )
                                Text(face.title, fontWeight = FontWeight.SemiBold)
                            }
                        }
                    }
                }
            }
        },
        confirmButton = {
            if (selectedProduct != null) {
                TextButton(onClick = { selectedProduct = null }) {
                    Text("Volver a productos")
                }
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancelar")
            }
        }
    )
}
