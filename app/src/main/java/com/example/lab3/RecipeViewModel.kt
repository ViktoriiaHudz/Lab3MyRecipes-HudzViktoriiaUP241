package com.example.lab3

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class RecipeViewModel : ViewModel() {

    private val _recipes = MutableStateFlow(
        listOf(
            Recipe(
                id = 1,
                name = "Паста Карбонара",
                ingredients = "Спагеті, бекон, яйця, пармезан, перець",
                instructions = "1. Відварити спагеті.\n2. Обсмажити бекон.\n3. Змішати яйця з сиром.\n4. Поєднати всі інгредієнти.",
                cookingTime = 25,
                difficulty = "Середньо"
            ),
            Recipe(
                id = 2,
                name = "Омлет",
                ingredients = "Яйця, молоко, сіль, масло",
                instructions = "1. Збити яйця з молоком.\n2. Додати сіль.\n3. Розігріти сковорідку.\n4. Посмажити омлет до готовності.",
                cookingTime = 10,
                difficulty = "Легко"
            ),
            Recipe(
                id = 3,
                name = "Шоколадний кекс",
                ingredients = "Борошно, цукор, яйця, какао, молоко, масло",
                instructions = "1. Змішати сухі інгредієнти.\n2. Додати яйця, молоко та масло.\n3. Перемішати тісто.\n4. Випікати 30 хвилин.",
                cookingTime = 40,
                difficulty = "Складно"
            )
        )
    )

    val recipes: StateFlow<List<Recipe>> = _recipes.asStateFlow()

    private var nextId = 4

    // Отримання рецепту за ID
    fun getRecipeById(id: Int): Recipe? {
        return _recipes.value.find { it.id == id }
    }

    // Додавання рецепту
    fun addRecipe(
        name: String,
        ingredients: String,
        instructions: String,
        cookingTime: Int,
        difficulty: String
    ) {
        val newRecipe = Recipe(
            id = nextId++,
            name = name,
            ingredients = ingredients,
            instructions = instructions,
            cookingTime = cookingTime,
            difficulty = difficulty
        )

        _recipes.value = _recipes.value + newRecipe
    }

    // Редагування рецепту
    fun updateRecipe(
        id: Int,
        name: String,
        ingredients: String,
        instructions: String,
        cookingTime: Int,
        difficulty: String
    ) {
        _recipes.value = _recipes.value.map { recipe ->
            if (recipe.id == id) {
                recipe.copy(
                    name = name,
                    ingredients = ingredients,
                    instructions = instructions,
                    cookingTime = cookingTime,
                    difficulty = difficulty
                )
            } else {
                recipe
            }
        }
    }

    // Видалення рецепту
    fun deleteRecipe(id: Int) {
        _recipes.value = _recipes.value.filter { it.id != id }
    }
}
