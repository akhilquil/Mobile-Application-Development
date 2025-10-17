

package com.example.cupcakeapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.cupcakeapp.ui.screens.FlavorScreen
import com.example.cupcakeapp.ui.screens.PickupScreen
import com.example.cupcakeapp.ui.screens.StartScreen
import com.example.cupcakeapp.ui.screens.SummaryScreen
import com.example.cupcakeapp.ui.viewmodel.OrderViewModel

enum class CupcakeScreen { Start, Flavor, Pickup, Summary }

@Composable
fun CupcakeNavHost(
    navController: NavHostController,
    viewModel: OrderViewModel
) {
    NavHost(navController = navController, startDestination = CupcakeScreen.Start.name) {

        composable(CupcakeScreen.Start.name) {
            StartScreen(onNext = { qty ->
                viewModel.setQuantity(qty)
                navController.navigate(CupcakeScreen.Flavor.name)
            })
        }

        composable(CupcakeScreen.Flavor.name) {
            FlavorScreen(
                onNext = { navController.navigate(CupcakeScreen.Pickup.name) },
                onCancel = {
                    viewModel.resetOrder()
                    navController.popBackStack(CupcakeScreen.Start.name, inclusive = false)
                },
                viewModel = viewModel
            )
        }

        composable(CupcakeScreen.Pickup.name) {
            PickupScreen(
                onNext = { navController.navigate(CupcakeScreen.Summary.name) },
                onCancel = {
                    viewModel.resetOrder()
                    navController.popBackStack(CupcakeScreen.Start.name, inclusive = false)
                },
                viewModel = viewModel
            )
        }

        composable(CupcakeScreen.Summary.name) {
            SummaryScreen(
                viewModel = viewModel,
                onCancel = {
                    viewModel.resetOrder()
                    navController.popBackStack(CupcakeScreen.Start.name, inclusive = false)
                }
            )
        }
    }
}
