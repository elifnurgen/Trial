package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.QrCodeScanner
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.QrCodeScanner
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.ai.configureAppCheck
import com.example.model.stringsFor
import com.example.ui.screens.HealthInfoScreen
import com.example.ui.screens.HistoryScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.IngredientAnalysisScreen
import com.example.ui.screens.ProductReportScreen
import com.example.ui.screens.ProductScannerScreen
import com.example.ui.screens.ProfileSettingsScreen
import com.example.ui.theme.ChemScanTheme
import com.example.ui.theme.DeepNavy
import com.example.ui.theme.TurquoiseAccent
import com.example.ui.theme.TurquoiseSoftBg
import com.example.viewmodel.ChemScanViewModel

object ChemRoutes {
    const val HOME = "home"
    const val SCANNER = "scanner"
    const val HISTORY = "history"
    const val PROFILE = "profile"
    const val ANALYSIS = "ingredient_analysis"
    const val HEALTH_INFO = "health_info"
    const val REPORT = "product_report"
}

private data class TopLevelTab(
    val route: String,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        configureAppCheck(this, intent)
        enableEdgeToEdge()
        setContent {
            val viewModel: ChemScanViewModel = viewModel()
            val settings by viewModel.userSettings.collectAsStateWithLifecycle()

            ChemScanTheme(darkTheme = settings.darkMode) {
                ChemScanApp(viewModel = viewModel)
            }
        }
    }
}

@Composable
fun ChemScanApp(
    viewModel: ChemScanViewModel
) {
    val navController = rememberNavController()
    val settings by viewModel.userSettings.collectAsStateWithLifecycle()
    val historyList by viewModel.historyList.collectAsStateWithLifecycle()
    val currentAnalysis by viewModel.currentAnalysis.collectAsStateWithLifecycle()
    val selectedIngredient by viewModel.selectedIngredient.collectAsStateWithLifecycle()
    val scannerState by viewModel.scannerState.collectAsStateWithLifecycle()
    val allIngredients by viewModel.allIngredients.collectAsStateWithLifecycle()
    val discoveredIngredients by viewModel.discoveredIngredients.collectAsStateWithLifecycle()
    val ingredientAiState by viewModel.ingredientAiState.collectAsStateWithLifecycle()
    val reportAiState by viewModel.reportAiState.collectAsStateWithLifecycle()
    val enrichmentAiState by viewModel.enrichmentAiState.collectAsStateWithLifecycle()
    val homeAiState by viewModel.homeAiState.collectAsStateWithLifecycle()
    val homeResearchState by viewModel.homeResearchState.collectAsStateWithLifecycle()

    val strings = stringsFor(settings.language)

    val tabs = listOf(
        TopLevelTab(ChemRoutes.HOME, strings.navHome, Icons.Rounded.Home, Icons.Outlined.Home, "nav_home"),
        TopLevelTab(ChemRoutes.SCANNER, strings.navScanner, Icons.Rounded.QrCodeScanner, Icons.Outlined.QrCodeScanner, "nav_scanner"),
        TopLevelTab(ChemRoutes.HISTORY, strings.navHistory, Icons.Rounded.History, Icons.Outlined.History, "nav_history"),
        TopLevelTab(ChemRoutes.PROFILE, strings.navProfile, Icons.Rounded.Person, Icons.Outlined.Person, "nav_profile")
    )

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination
    val isTopLevelRoute = tabs.any { tab ->
        currentDestination?.hierarchy?.any { it.route == tab.route } == true
    }

    fun navigateToTab(route: String) {
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useNavRail = maxWidth >= 600.dp

        Scaffold(
            modifier = Modifier.fillMaxSize(),
            contentWindowInsets = WindowInsets.safeDrawing,
            bottomBar = {
                if (isTopLevelRoute && !useNavRail) {
                    NavigationBar(
                        containerColor = MaterialTheme.colorScheme.surface,
                        tonalElevation = 2.dp
                    ) {
                        tabs.forEach { tab ->
                            val selected = currentDestination?.hierarchy?.any { it.route == tab.route } == true
                            NavigationBarItem(
                                selected = selected,
                                onClick = { navigateToTab(tab.route) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                        contentDescription = tab.label
                                    )
                                },
                                label = { Text(text = tab.label) },
                                modifier = Modifier.testTag(tab.testTag),
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = DeepNavy,
                                    selectedTextColor = DeepNavy,
                                    indicatorColor = TurquoiseSoftBg,
                                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (isTopLevelRoute && useNavRail) {
                    NavigationRail(
                        modifier = Modifier.fillMaxHeight(),
                        containerColor = MaterialTheme.colorScheme.surface
                    ) {
                        tabs.forEach { tab ->
                            val selected = currentDestination?.hierarchy?.any { it.route == tab.route } == true
                            NavigationRailItem(
                                selected = selected,
                                onClick = { navigateToTab(tab.route) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                        contentDescription = tab.label
                                    )
                                },
                                label = { Text(text = tab.label) },
                                modifier = Modifier.testTag(tab.testTag),
                                colors = NavigationRailItemDefaults.colors(
                                    selectedIconColor = DeepNavy,
                                    selectedTextColor = DeepNavy,
                                    indicatorColor = TurquoiseSoftBg,
                                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            )
                        }
                    }
                }

                Box(modifier = Modifier.weight(1f).fillMaxHeight()) {
                    NavHost(
                        navController = navController,
                        startDestination = ChemRoutes.HOME
                    ) {
                        composable(ChemRoutes.HOME) {
                            HomeScreen(
                                strings = strings,
                                settings = settings,
                                allIngredients = allIngredients,
                                discoveredIngredients = discoveredIngredients,
                                recentProducts = historyList,
                                homeAiState = homeAiState,
                                homeResearchState = homeResearchState,
                                onAskHomeAi = viewModel::askHomeAi,
                                onResearchAndAddIngredient = viewModel::researchAndAddIngredient,
                                onScanProductClick = { navigateToTab(ChemRoutes.SCANNER) },
                                onImagePickedForScan = { uri ->
                                    viewModel.onImagePicked(uri)
                                    navigateToTab(ChemRoutes.SCANNER)
                                },
                                onManualEntryClick = {
                                    viewModel.prepareManualEntryPreset()
                                    navigateToTab(ChemRoutes.SCANNER)
                                },
                                onSearchAnalyzeInScanner = { query ->
                                    viewModel.prepareManualEntryWithText(query)
                                    navigateToTab(ChemRoutes.SCANNER)
                                },
                                onProductClick = { productId ->
                                    viewModel.selectProductForAnalysis(productId)
                                    navController.navigate(ChemRoutes.ANALYSIS)
                                },
                                onIngredientClick = { ingredient ->
                                    viewModel.selectIngredient(ingredient)
                                    navController.navigate(ChemRoutes.HEALTH_INFO)
                                },
                                onSeeAllHistoryClick = { navigateToTab(ChemRoutes.HISTORY) }
                            )
                        }

                        composable(ChemRoutes.SCANNER) {
                            ProductScannerScreen(
                                strings = strings,
                                state = scannerState,
                                extraCatalog = discoveredIngredients,
                                onImagePicked = viewModel::onImagePicked,
                                onReadImageWithAi = viewModel::readSelectedImageWithAi,
                                onCategorySelected = viewModel::onCategorySelected,
                                onLoadSampleCleanser = viewModel::loadSampleCleanser,
                                onLoadSampleDetergent = viewModel::loadSampleDetergent,
                                onLoadSampleBeverage = viewModel::loadSampleBeverage,
                                onLoadSampleSnack = viewModel::loadSampleSnack,
                                onLoadSampleToothpaste = viewModel::loadSampleToothpaste,
                                onBarcodeChanged = viewModel::onBarcodeChanged,
                                onLookupBarcode = viewModel::lookupBarcode,
                                onProductNameChanged = viewModel::onProductNameChanged,
                                onManualIngredientsChanged = viewModel::onManualIngredientsChanged,
                                onAppendIngredient = viewModel::appendIngredientToManualInput,
                                onSetFeedback = viewModel::setScannerFeedback,
                                onAnalyzeClick = {
                                    viewModel.analyzeCurrentScannerInput {
                                        navController.navigate(ChemRoutes.ANALYSIS)
                                    }
                                }
                            )
                        }

                        composable(ChemRoutes.HISTORY) {
                            HistoryScreen(
                                historyList = historyList,
                                strings = strings,
                                settings = settings,
                                onOpenAnalysis = { productId ->
                                    viewModel.selectProductForAnalysis(productId)
                                    navController.navigate(ChemRoutes.ANALYSIS)
                                },
                                onOpenReport = { productId ->
                                    viewModel.selectProductForAnalysis(productId)
                                    navController.navigate(ChemRoutes.REPORT)
                                }
                            )
                        }

                        composable(ChemRoutes.PROFILE) {
                            ProfileSettingsScreen(
                                strings = strings,
                                settings = settings,
                                onSaveProfile = viewModel::updateProfile,
                                onLanguageChange = viewModel::updateLanguage,
                                onShowDemoLabelsChange = viewModel::updateShowDemoLabels,
                                onShowUncertainChange = viewModel::updateShowUncertainDetails,
                                onDarkModeChange = viewModel::updateDarkMode,
                                onClearManualHistory = viewModel::clearCustomHistory
                            )
                        }

                        composable(ChemRoutes.ANALYSIS) {
                            IngredientAnalysisScreen(
                                product = currentAnalysis,
                                strings = strings,
                                settings = settings,
                                enrichmentAiState = enrichmentAiState,
                                onBackClick = { navController.popBackStack() },
                                onIngredientClick = { ingredient ->
                                    viewModel.selectIngredient(ingredient)
                                    navController.navigate(ChemRoutes.HEALTH_INFO)
                                },
                                onOpenReportClick = {
                                    navController.navigate(ChemRoutes.REPORT)
                                },
                                onEnrichWithAi = viewModel::enrichUnrecognizedIngredientsWithAi
                            )
                        }

                        composable(ChemRoutes.HEALTH_INFO) {
                            HealthInfoScreen(
                                ingredient = selectedIngredient,
                                strings = strings,
                                settings = settings,
                                aiState = ingredientAiState,
                                onAskQuestion = viewModel::askIngredientQuestion,
                                onBackClick = { navController.popBackStack() }
                            )
                        }

                        composable(ChemRoutes.REPORT) {
                            ProductReportScreen(
                                product = currentAnalysis,
                                strings = strings,
                                settings = settings,
                                aiState = reportAiState,
                                onAskQuestion = viewModel::askProductReportQuestion,
                                onBackClick = { navController.popBackStack() },
                                onIngredientClick = { ingredient ->
                                    viewModel.selectIngredient(ingredient)
                                    navController.navigate(ChemRoutes.HEALTH_INFO)
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}
