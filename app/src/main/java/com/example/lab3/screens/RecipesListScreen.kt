
package com.example.lab3.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.lab3.Recipe

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RecipesListScreen(
    recipes: List<Recipe>,
    onAddClick: () -> Unit,
    onRecipeClick: (Int) -> Unit
) {
    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,

        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Мої рецепти",
                        style = MaterialTheme.typography.titleLarge
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        },

        floatingActionButton = {
            FloatingActionButton(
                onClick = onAddClick,
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            ) {
                Text(
                    "+",
                    style = MaterialTheme.typography.headlineMedium
                )
            }
        }
    ) { paddingValues ->

        if (recipes.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentAlignment = Alignment.Center
            ) {
                Text("Поки що рецептів немає 🍯")
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                items(recipes) { recipe ->

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                onRecipeClick(recipe.id)
                            },
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surface
                        ),
                        elevation = CardDefaults.cardElevation(
                            defaultElevation = 3.dp
                        )
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(18.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {

                            val emoji = when {
                                recipe.name.contains(
                                    "паст", ignoreCase = true
                                ) -> "🍝"

                                recipe.name.contains(
                                    "салат", ignoreCase = true
                                ) -> "🥗"

                                recipe.name.contains(
                                    "торт", ignoreCase = true
                                ) -> "🍰"

                                recipe.name.contains(
                                    "суп", ignoreCase = true
                                ) -> "🍲"

                                recipe.name.contains(
                                    "омлет", ignoreCase = true
                                ) -> "🍳"

                                else -> "🍽️"
                            }

                            Text(
                                text = emoji,
                                style = MaterialTheme.typography.displaySmall
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            Text(
                                text = recipe.name,
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )

                            Spacer(modifier = Modifier.height(6.dp))

                            Text(
                                text = "${recipe.cookingTime} хвилин • ${recipe.difficulty}",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }
    }
}
