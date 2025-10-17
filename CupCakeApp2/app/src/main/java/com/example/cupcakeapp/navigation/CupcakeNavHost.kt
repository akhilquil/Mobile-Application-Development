package com.example.cupcakeapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.cupcakeapp.screens.FlavorScreen
import com.example.cupcakeapp.screens.PickupScreen
import com.example.cupcakeapp.screens.StartScreen
import com.example.cupcakeapp.screens.SummaryScreen
import com.example.cupcakeapp.viewmodel.OrderViewModel

enum class CupcakeScreen{ Start,Flavor,Pickup,Summary }
@Composable
fun CupcakeNavHost(navController: NavHostController,viewModel: OrderViewModel){
    NavHost(navController, startDestination = CupcakeScreen.Start.name) {
        composable(CupcakeScreen.Start.name) {
            StartScreen(onNext={qty->
                viewModel.setQuantity(qty)
                navController.navigate(CupcakeScreen.Flavor.name)

            })
        }
        composable(CupcakeScreen.Flavor.name) {
            FlavorScreen(onNext = {
                navController.navigate(CupcakeScreen.Pickup.name) },
                onCancel = {
                    viewModel.resetOrder()
                    navController.popBackStack(CupcakeScreen.Start.name,inclusive = false)
                },viewModel=viewModel)
        }
        composable(CupcakeScreen.Pickup.name) {
            PickupScreen(onNext = {
                navController.navigate(CupcakeScreen.Summary.name)
            }, onCancel = {
                viewModel.resetOrder()
                navController.popBackStack(CupcakeScreen.Start.name,inclusive = false)
            },viewModel=viewModel)
        }
        composable ( CupcakeScreen.Summary.name ){
            SummaryScreen(onCancel = {
                viewModel.resetOrder()
                navController.popBackStack(CupcakeScreen.Start.name,inclusive = false)

            },viewModel=viewModel)
        }
    }
}