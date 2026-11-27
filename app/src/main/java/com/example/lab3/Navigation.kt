package com.example.lab3

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.lab3.data.local.DatabaseProvider
import com.example.lab3.data.repository.RecipeRepository
import com.example.lab3.screens.AddRecipeScreen
import com.example.lab3.screens.DetailsRecipeScreen
import com.example.lab3.screens.RecipesListScreen

@Composable
fun Navigation() {

    val context = LocalContext.current.applicationContext

    val database = remember {
        DatabaseProvider.getDatabase(context)
    }

    val repository = remember {
        RecipeRepository(database.recipeDao())
    }

    val factory = remember {
        RecipeViewModelFactory(repository)
    }

    val recipeViewModel: RecipeViewModel = viewModel(
        factory = factory
    )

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

            if (recipeId == null) {

                AddRecipeScreen(
                    recipe = null,

                    onSave = { name, ingredients, instructions, time, difficulty ->

                        recipeViewModel.addRecipe(
                            name,
                            ingredients,
                            instructions,
                            time,
                            difficulty
                        )

                        navController.popBackStack()
                    },

                    onCancel = {
                        navController.popBackStack()
                    }
                )

            } else {

                val recipeFlow = remember(recipeId) {
                    recipeViewModel.getRecipeById(recipeId)
                }

                val recipe by recipeFlow.collectAsState(initial = null)

                if (recipe != null) {

                    AddRecipeScreen(
                        recipe = recipe,

                        onSave = { name, ingredients, instructions, time, difficulty ->

                            recipeViewModel.updateRecipe(
                                recipeId,
                                name,
                                ingredients,
                                instructions,
                                time,
                                difficulty
                            )

                            navController.popBackStack()
                        },

                        onCancel = {
                            navController.popBackStack()
                        }
                    )

                } else {
                    LoadingScreen()
                }
            }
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
                ?.getInt("recipeId") ?: 0

            val recipeFlow = remember(recipeId) {
                recipeViewModel.getRecipeById(recipeId)
            }

            val recipe by recipeFlow.collectAsState(initial = null)

            if (recipe != null) {

                DetailsRecipeScreen(
                    recipe = recipe!!,

                    onBackClick = {
                        navController.popBackStack()
                    },

                    onEditClick = {
                        navController.navigate(
                            "add?recipeId=${recipe!!.id}"
                        )
                    },

                    onDeleteClick = {
                        recipeViewModel.deleteRecipe(recipe!!.id)
                        navController.popBackStack()
                    }
                )

            } else {
                LoadingScreen(
                    onBackClick = {
                        navController.popBackStack()
                    }
                )
            }
        }
    }
}

@Composable
fun LoadingScreen(
    onBackClick: (() -> Unit)? = null
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        CircularProgressIndicator(
            color = MaterialTheme.colorScheme.primary
        )

        Text("Завантаження рецепту...")

        if (onBackClick != null) {
            Button(onClick = onBackClick) {
                Text("Назад")
            }
        }
    }
}
