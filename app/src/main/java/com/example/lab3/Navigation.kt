package com.example.lab3

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.lab3.screens.AddRecipeScreen
import com.example.lab3.screens.DetailsRecipeScreen
import com.example.lab3.screens.RecipesListScreen

@Composable
fun Navigation(
    recipeViewModel: RecipeViewModel = viewModel()
) {
    val navController = rememberNavController()

    val recipes by recipeViewModel.recipes.collectAsState()

    NavHost(
        navController = navController,
        startDestination = "recipes"
    ) {

        // Екран 1: Список рецептів
        composable("recipes") {

            RecipesListScreen(
                recipes = recipes,

                onAddClick = {
                    navController.navigate("add")
                },

                onRecipeClick = { recipeId ->
                    navController.navigate("details/$recipeId")
                }
            )
        }

        // Екран 2: Додавання та редагування
        composable(
            route = "add?recipeId={recipeId}",
            arguments = listOf(
                navArgument("recipeId") {
                    type = NavType.StringType
                    nullable = true
                    defaultValue = null
                }
            )
        ) { backStackEntry ->

            val recipeId = backStackEntry.arguments
                ?.getString("recipeId")
                ?.toIntOrNull()

            val existingRecipe = recipeId?.let {
                recipeViewModel.getRecipeById(it)
            }

            AddRecipeScreen(
                recipe = existingRecipe,

                onSave = { name, ingredients, instructions, time, difficulty ->

                    if (recipeId == null) {
                        recipeViewModel.addRecipe(
                            name,
                            ingredients,
                            instructions,
                            time,
                            difficulty
                        )
                    } else {
                        recipeViewModel.updateRecipe(
                            recipeId,
                            name,
                            ingredients,
                            instructions,
                            time,
                            difficulty
                        )
                    }

                    navController.popBackStack()
                },

                onCancel = {
                    navController.popBackStack()
                }
            )
        }

        // Екран 3: Деталі рецепту
        composable(
            route = "details/{recipeId}",
            arguments = listOf(
                navArgument("recipeId") {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->

            val recipeId = backStackEntry.arguments
                ?.getInt("recipeId")

            val recipe = recipeId?.let {
                recipeViewModel.getRecipeById(it)
            }

            if (recipe != null) {

                DetailsRecipeScreen(
                    recipe = recipe,

                    onBackClick = {
                        navController.popBackStack()
                    },

                    onEditClick = {
                        navController.navigate("add?recipeId=${recipe.id}")
                    },

                    onDeleteClick = {
                        recipeViewModel.deleteRecipe(recipe.id)

                        navController.popBackStack()
                    }
                )

            } else {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text("Рецепт не знайдено")

                    Button(
                        onClick = {
                            navController.popBackStack()
                        }
                    ) {
                        Text("Назад")
                    }
                }
            }
        }
    }
}

