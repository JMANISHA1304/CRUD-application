package com.example.crudapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.crudapp.data.User
import com.example.crudapp.ui.AddEditUserScreen
import com.example.crudapp.ui.UserListScreen

@Composable
fun AppNavigation(
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = "user_list"
    ) {
        composable("user_list") {
            UserListScreen(
                onNavigateToAdd = {
                    navController.navigate("add_user")
                },
                onNavigateToEdit = { user ->
                    navController.navigate("edit_user/${user.id}")
                }
            )
        }

        composable("add_user") {
            AddEditUserScreen(
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }

        composable("edit_user/{userId}") { backStackEntry ->
            val userId = backStackEntry.arguments?.getString("userId")?.toLongOrNull()
            // In a real app, you'd fetch the user by ID from the database
            // For simplicity, we'll pass null and let the screen handle it
            AddEditUserScreen(
                user = null, // You'd fetch this from the database
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}
