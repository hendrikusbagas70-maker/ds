package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.automirrored.outlined.MenuBook
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.MedicalServices
import androidx.compose.material.icons.outlined.Build
import androidx.compose.material.icons.outlined.MedicalServices
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.ui.DiagnosaAcViewModel
import com.example.ui.screens.ComponentDetailScreen
import com.example.ui.screens.ComponentsScreen
import com.example.ui.screens.DiagnoseScreen
import com.example.ui.screens.DiagnosisResultScreen
import com.example.ui.screens.ManualBookDetailScreen
import com.example.ui.screens.ManualBookScreen
import com.example.ui.theme.DiagnosaAcTheme

object Routes {
  const val ROUTE_DIAGNOSE = "diagnose"
  const val ROUTE_DIAGNOSIS_RESULT = "diagnosis_result"
  const val ROUTE_COMPONENTS = "components"
  const val ROUTE_MANUALS = "manuals"
  const val ROUTE_COMPONENT_DETAIL = "component_detail/{componentId}"
  const val ROUTE_MANUAL_DETAIL = "manual_detail/{manualBookId}"

  fun componentDetail(componentId: String) = "component_detail/$componentId"
  fun manualDetail(manualBookId: String) = "manual_detail/$manualBookId"
}

private data class TopDestination(
  val route: String,
  val labelRes: Int,
  val selectedIcon: ImageVector,
  val unselectedIcon: ImageVector,
  val testTag: String,
)

private val topDestinations =
  listOf(
    TopDestination(
      route = Routes.ROUTE_DIAGNOSE,
      labelRes = R.string.nav_diagnosa,
      selectedIcon = Icons.Filled.MedicalServices,
      unselectedIcon = Icons.Outlined.MedicalServices,
      testTag = "nav_diagnosa",
    ),
    TopDestination(
      route = Routes.ROUTE_COMPONENTS,
      labelRes = R.string.nav_komponen,
      selectedIcon = Icons.Filled.Build,
      unselectedIcon = Icons.Outlined.Build,
      testTag = "nav_komponen",
    ),
    TopDestination(
      route = Routes.ROUTE_MANUALS,
      labelRes = R.string.nav_manual,
      selectedIcon = Icons.AutoMirrored.Filled.MenuBook,
      unselectedIcon = Icons.AutoMirrored.Outlined.MenuBook,
      testTag = "nav_manual",
    ),
  )

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge(
      statusBarStyle = SystemBarStyle.light(android.graphics.Color.TRANSPARENT, android.graphics.Color.TRANSPARENT),
      navigationBarStyle = SystemBarStyle.light(android.graphics.Color.WHITE, android.graphics.Color.WHITE),
    )
    setContent {
      DiagnosaAcTheme {
        DiagnosaAcApp()
      }
    }
  }
}

@Composable
fun DiagnosaAcApp(viewModel: DiagnosaAcViewModel = viewModel()) {
  val uiState by viewModel.uiState.collectAsStateWithLifecycle()
  val navController = rememberNavController()
  val navBackStackEntry by navController.currentBackStackEntryAsState()
  val currentDestination = navBackStackEntry?.destination
  val isTopLevelRoute =
    topDestinations.any { dest ->
      currentDestination?.hierarchy?.any { it.route == dest.route } == true
    }

  BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
    val useNavRail = maxWidth >= 600.dp

    Scaffold(
      modifier = Modifier.fillMaxSize(),
      contentWindowInsets = WindowInsets.safeDrawing,
      bottomBar = {
        if (isTopLevelRoute && !useNavRail) {
          NavigationBar {
            topDestinations.forEach { dest ->
              val selected =
                currentDestination?.hierarchy?.any { it.route == dest.route } == true
              val label = stringResource(dest.labelRes)
              NavigationBarItem(
                selected = selected,
                onClick = {
                  navController.navigate(dest.route) {
                    popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                    launchSingleTop = true
                    restoreState = true
                  }
                },
                icon = {
                  Icon(
                    imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                    contentDescription = label,
                  )
                },
                label = { Text(label) },
                modifier = Modifier.testTag(dest.testTag),
              )
            }
          }
        }
      },
    ) { innerPadding ->
      Row(modifier = Modifier.fillMaxSize().padding(innerPadding)) {
        if (isTopLevelRoute && useNavRail) {
          NavigationRail {
            topDestinations.forEach { dest ->
              val selected =
                currentDestination?.hierarchy?.any { it.route == dest.route } == true
              val label = stringResource(dest.labelRes)
              NavigationRailItem(
                selected = selected,
                onClick = {
                  navController.navigate(dest.route) {
                    popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                    launchSingleTop = true
                    restoreState = true
                  }
                },
                icon = {
                  Icon(
                    imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                    contentDescription = label,
                  )
                },
                label = { Text(label) },
                modifier = Modifier.testTag(dest.testTag),
              )
            }
          }
        }

        NavHost(
          navController = navController,
          startDestination = Routes.ROUTE_DIAGNOSE,
          modifier =
            Modifier
              .weight(1f)
              .fillMaxSize()
              .widthIn(max = 840.dp)
              .align(Alignment.Top),
        ) {
          composable(Routes.ROUTE_DIAGNOSE) {
            DiagnoseScreen(
              uiState = uiState,
              onSelectBrand = viewModel::selectBrand,
              onSelectSystemType = viewModel::selectSystemType,
              onSelectCategory = viewModel::selectSymptomCategory,
              onToggleSymptom = viewModel::toggleSymptom,
              onQuickCheckSymptom = { symptomId ->
                viewModel.selectQuickSymptom(symptomId)
                navController.navigate(Routes.ROUTE_DIAGNOSIS_RESULT)
              },
              onNavigateToResults = {
                navController.navigate(Routes.ROUTE_DIAGNOSIS_RESULT)
              },
              onClearSymptoms = viewModel::clearSelectedSymptoms,
            )
          }

          composable(Routes.ROUTE_DIAGNOSIS_RESULT) {
            DiagnosisResultScreen(
              uiState = uiState,
              onBack = { navController.popBackStack() },
              onOpenComponentDetail = { compId ->
                navController.navigate(Routes.componentDetail(compId))
              },
              onOpenManualBook = { manualId ->
                navController.navigate(Routes.manualDetail(manualId))
              },
            )
          }

          composable(Routes.ROUTE_COMPONENTS) {
            ComponentsScreen(
              uiState = uiState,
              onSearchChange = viewModel::updateComponentSearch,
              onSelectActionFilter = viewModel::selectComponentActionFilter,
              onOpenComponentDetail = { compId ->
                navController.navigate(Routes.componentDetail(compId))
              },
              onOpenManualBook = { manualId ->
                navController.navigate(Routes.manualDetail(manualId))
              },
            )
          }

          composable(Routes.ROUTE_MANUALS) {
            ManualBookScreen(
              uiState = uiState,
              onSelectBrand = viewModel::selectBrand,
              onSearchChange = viewModel::updateManualSearch,
              onOpenManualBook = { manualId ->
                navController.navigate(Routes.manualDetail(manualId))
              },
              onOpenComponentDetail = { compId ->
                navController.navigate(Routes.componentDetail(compId))
              },
            )
          }

          composable(
            route = Routes.ROUTE_COMPONENT_DETAIL,
            arguments = listOf(navArgument("componentId") { type = NavType.StringType }),
          ) { entry ->
            val componentId = entry.arguments?.getString("componentId").orEmpty()
            ComponentDetailScreen(
              componentId = componentId,
              selectedBrand = uiState.selectedBrand,
              onBack = { navController.popBackStack() },
              onOpenManualBook = { manualId ->
                navController.navigate(Routes.manualDetail(manualId))
              },
            )
          }

          composable(
            route = Routes.ROUTE_MANUAL_DETAIL,
            arguments = listOf(navArgument("manualBookId") { type = NavType.StringType }),
          ) { entry ->
            val manualBookId = entry.arguments?.getString("manualBookId").orEmpty()
            ManualBookDetailScreen(
              manualBookId = manualBookId,
              selectedBrand = uiState.selectedBrand,
              checkedSteps = uiState.checkedManualSteps,
              onToggleStep = viewModel::toggleManualStep,
              onResetChecklist = viewModel::resetManualChecklist,
              onBack = { navController.popBackStack() },
              onOpenComponentDetail = { compId ->
                navController.navigate(Routes.componentDetail(compId))
              },
            )
          }
        }
      }
    }
  }
}
