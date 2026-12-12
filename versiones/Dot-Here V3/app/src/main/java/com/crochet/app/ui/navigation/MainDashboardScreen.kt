package com.crochet.app.ui.navigation

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Label
import androidx.compose.material.icons.filled.Analytics
import androidx.compose.material.icons.filled.CenterFocusStrong
import androidx.compose.material.icons.filled.Inventory2
import androidx.compose.material.icons.filled.ViewInAr
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.hilt.navigation.compose.hiltViewModel
import com.crochet.app.ui.inventory.InventoryViewModel
import com.crochet.app.ui.inventory.MaterialListScreen
import com.crochet.app.ui.products.ProductListScreen
import com.crochet.app.ui.products.ProductViewModel
import com.crochet.app.ui.tags.TagManagerDialog
import com.crochet.app.ui.vision.EvaluationToolScreen
import com.crochet.app.ui.vision.StitchCaptureScreen
import com.crochet.app.ui.vision.VisionViewModel

/**
 * Contenedor principal con barra de navegación inferior (NavigationBar)
 * que unifica V1 (Insumos), V2 (Productos) y V3 (Contar Puntos IA / Validación de Precisión).
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainDashboardScreen(
    onNavigateToCreateMaterial: () -> Unit,
    onNavigateToMaterialDetail: (Long) -> Unit,
    onNavigateToCreateProduct: () -> Unit,
    onNavigateToProductDetail3D: (Long) -> Unit,
    onNavigateToStitchAnalysisResult: () -> Unit
) {
    val inventoryViewModel: InventoryViewModel = hiltViewModel()
    val productViewModel: ProductViewModel = hiltViewModel()
    val visionViewModel: VisionViewModel = hiltViewModel()

    val inventoryUiState by inventoryViewModel.uiState.collectAsState()
    var selectedTabIndex by rememberSaveable { mutableIntStateOf(0) }
    var showTagDialog by remember { mutableStateOf(false) }

    if (showTagDialog) {
        TagManagerDialog(
            tags = inventoryUiState.allTags,
            onDismissRequest = { showTagDialog = false },
            onCreateTag = { name, hex -> inventoryViewModel.createTag(name, hex) },
            onDeleteTag = { id -> inventoryViewModel.deleteTag(id) }
        )
    }

    val topBarTitle = when (selectedTabIndex) {
        0 -> "Insumos"
        1 -> "Productos"
        2 -> "Contar Puntos (IA)"
        else -> "Validación de Precisión"
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = topBarTitle,
                        fontWeight = FontWeight.Bold
                    )
                },
                actions = {
                    if (selectedTabIndex == 0 || selectedTabIndex == 1) {
                        IconButton(onClick = { showTagDialog = true }) {
                            Icon(imageVector = Icons.AutoMirrored.Filled.Label, contentDescription = "Gestionar Etiquetas")
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary,
                    actionIconContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        },
        bottomBar = {
            NavigationBar(
                containerColor = MaterialTheme.colorScheme.surface
            ) {
                NavigationBarItem(
                    selected = selectedTabIndex == 0,
                    onClick = { selectedTabIndex = 0 },
                    icon = { Icon(imageVector = Icons.Default.Inventory2, contentDescription = "Insumos") },
                    label = { Text("Insumos", maxLines = 1, overflow = TextOverflow.Ellipsis) }
                )
                NavigationBarItem(
                    selected = selectedTabIndex == 1,
                    onClick = { selectedTabIndex = 1 },
                    icon = { Icon(imageVector = Icons.Default.ViewInAr, contentDescription = "Productos") },
                    label = { Text("Productos", maxLines = 1, overflow = TextOverflow.Ellipsis) }
                )
                NavigationBarItem(
                    selected = selectedTabIndex == 2,
                    onClick = { selectedTabIndex = 2 },
                    icon = { Icon(imageVector = Icons.Default.CenterFocusStrong, contentDescription = "Contar Puntos (IA)") },
                    label = { Text("Contar (IA)", maxLines = 1, overflow = TextOverflow.Ellipsis) }
                )
                NavigationBarItem(
                    selected = selectedTabIndex == 3,
                    onClick = { selectedTabIndex = 3 },
                    icon = { Icon(imageVector = Icons.Default.Analytics, contentDescription = "Validación de Precisión") },
                    label = { Text("Validación", maxLines = 1, overflow = TextOverflow.Ellipsis) }
                )
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            when (selectedTabIndex) {
                0 -> {
                    MaterialListScreen(
                        viewModel = inventoryViewModel,
                        onNavigateToCreate = onNavigateToCreateMaterial,
                        onNavigateToDetail = onNavigateToMaterialDetail
                    )
                }
                1 -> {
                    ProductListScreen(
                        viewModel = productViewModel,
                        onNavigateToCreate = onNavigateToCreateProduct,
                        onNavigateToDetail3D = onNavigateToProductDetail3D
                    )
                }
                2 -> {
                    StitchCaptureScreen(
                        viewModel = visionViewModel,
                        onNavigateToResult = onNavigateToStitchAnalysisResult,
                        showTopBar = false
                    )
                }
                3 -> {
                    EvaluationToolScreen(
                        viewModel = visionViewModel,
                        showTopBar = false
                    )
                }
            }
        }
    }
}
