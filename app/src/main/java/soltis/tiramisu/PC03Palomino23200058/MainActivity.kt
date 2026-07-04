package soltis.tiramisu.PC03Palomino23200058

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import soltis.tiramisu.PC03Palomino23200058.ui.AuthViewModel
import soltis.tiramisu.PC03Palomino23200058.ui.CurrencyConverterScreen
import soltis.tiramisu.PC03Palomino23200058.ui.CurrencyViewModel
import soltis.tiramisu.PC03Palomino23200058.ui.LoginScreen
import soltis.tiramisu.PC03Palomino23200058.ui.theme.PC3Theme

// Main Activity with Navigation for Login and Currency Converter
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PC3Theme {
                val navController = rememberNavController()
                val authViewModel: AuthViewModel = viewModel()
                val currencyViewModel: CurrencyViewModel = viewModel()

                val startDestination = if (authViewModel.isUserLoggedIn) "converter" else "login"

                NavHost(navController = navController, startDestination = startDestination) {
                    composable("login") {
                        LoginScreen(
                            viewModel = authViewModel,
                            onLoginSuccess = {
                                navController.navigate("converter") {
                                    popUpTo("login") { inclusive = true }
                                }
                            }
                        )
                    }
                    composable("converter") {
                        CurrencyConverterScreen(
                            viewModel = currencyViewModel,
                            onLogout = {
                                authViewModel.logout {
                                    navController.navigate("login") {
                                        popUpTo("converter") { inclusive = true }
                                    }
                                }
                            }
                        )
                    }
                }
            }
        }
    }
}
