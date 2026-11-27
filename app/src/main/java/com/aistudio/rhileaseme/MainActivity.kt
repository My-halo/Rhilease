package com.aistudio.rhileaseme

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.aistudio.rhileaseme.ui.CatalogScreen
import com.aistudio.rhileaseme.ui.CatalogViewModel
import com.aistudio.rhileaseme.ui.SystemDetailScreen
import com.aistudio.rhileaseme.ui.theme.RhileasemeTheme

const val ROUTE_CATALOG = "catalog"
const val ROUTE_DETAIL = "detail"
const val ARG_SYSTEM_ID = "systemId"

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(Color.TRANSPARENT)
        )
        super.onCreate(savedInstanceState)
        setContent {
            RhileasemeTheme {
                RhileasemeApp()
            }
        }
    }
}

@Composable
fun RhileasemeApp(
    viewModel: CatalogViewModel = viewModel()
) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = ROUTE_CATALOG
    ) {
        composable(route = ROUTE_CATALOG) {
            CatalogScreen(
                viewModel = viewModel,
                onSelectSystem = { systemId ->
                    navController.navigate("$ROUTE_DETAIL/$systemId")
                }
            )
        }
        composable(
            route = "$ROUTE_DETAIL/{$ARG_SYSTEM_ID}",
            arguments = listOf(
                navArgument(ARG_SYSTEM_ID) { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val systemId = backStackEntry.arguments?.getString(ARG_SYSTEM_ID).orEmpty()
            val system = viewModel.getSystemById(systemId)
            SystemDetailScreen(
                system = system,
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}
