package com.example.lab3.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.lab3.Recipe

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddRecipeScreen(
    recipe: Recipe? = null,
    onSave: (
        String, String, String, Int, String
    ) -> Unit,
    onCancel: () -> Unit
) {
    var name by remember(recipe?.id) {
        mutableStateOf(recipe?.name ?: "")
    }

    var ingredients by remember(recipe?.id) {
        mutableStateOf(recipe?.ingredients ?: "")
    }

    var instructions by remember(recipe?.id) {
        mutableStateOf(recipe?.instructions ?: "")
    }

    var cookingTime by remember(recipe?.id) {
        mutableStateOf(recipe?.cookingTime?.toString() ?: "")
    }

    var difficulty by remember(recipe?.id) {
        mutableStateOf(recipe?.difficulty ?: "Легко")
    }

    var expanded by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        if (recipe == null) "Новий рецепт"
                        else "Редагування рецепту"
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {

            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Назва рецепту") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = ingredients,
                onValueChange = { ingredients = it },
                label = { Text("Інгредієнти") },
                modifier = Modifier.fillMaxWidth(),
                minLines = 3
            )

            OutlinedTextField(
                value = instructions,
                onValueChange = { instructions = it },
                label = { Text("Інструкція приготування") },
                modifier = Modifier.fillMaxWidth(),
                minLines = 4
            )

            OutlinedTextField(
                value = cookingTime,
                onValueChange = {
                    cookingTime = it.filter { char -> char.isDigit() }
                },
                label = { Text("Час приготування (хв)") },
                modifier = Modifier.fillMaxWidth()
            )

            ExposedDropdownMenuBox(
                expanded = expanded,
                onExpandedChange = { expanded = !expanded }
            ) {
                OutlinedTextField(
                    value = difficulty,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Складність") },
                    trailingIcon = {
                        ExposedDropdownMenuDefaults.TrailingIcon(
                            expanded = expanded
                        )
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .menuAnchor(
                            MenuAnchorType.PrimaryNotEditable
                        )
                )

                ExposedDropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {
                    listOf("Легко", "Середньо", "Складно")
                        .forEach { option ->
                            DropdownMenuItem(
                                text = { Text(option) },
                                onClick = {
                                    difficulty = option
                                    expanded = false
                                }
                            )
                        }
                }
            }

            Button(
                onClick = {
                    val time = cookingTime.toIntOrNull()

                    if (
                        name.isNotBlank() &&
                        ingredients.isNotBlank() &&
                        instructions.isNotBlank() &&
                        time != null && time > 0
                    ) {
                        onSave(
                            name,
                            ingredients,
                            instructions,
                            time,
                            difficulty
                        )
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Зберегти")
            }

            OutlinedButton(
                onClick = onCancel,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Скасувати")
            }
        }
    }
}
