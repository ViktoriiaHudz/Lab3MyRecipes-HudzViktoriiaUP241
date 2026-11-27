package com.example.lab3

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.lab3.data.repository.RecipeRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.Flow

class RecipeViewModel(
    private val repository: RecipeRepository
) : ViewModel() {

    val recipes: StateFlow<List<Recipe>> =
        repository.recipes.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun getRecipeById(id: Int): Flow<Recipe?> {
        return repository.getRecipeById(id)
    }

    fun addRecipe(
        name: String,
        ingredients: String,
        instructions: String,
        cookingTime: Int,
        difficulty: String
    ) {
        viewModelScope.launch {
            val recipe = Recipe(
                id = 0,
                name = name,
                ingredients = ingredients,
                instructions = instructions,
                cookingTime = cookingTime,
                difficulty = difficulty
            )

            repository.addRecipe(recipe)
        }
    }

    fun updateRecipe(
        id: Int,
        name: String,
        ingredients: String,
        instructions: String,
        cookingTime: Int,
        difficulty: String
    ) {
        viewModelScope.launch {
            val recipe = Recipe(
                id = id,
                name = name,
                ingredients = ingredients,
                instructions = instructions,
                cookingTime = cookingTime,
                difficulty = difficulty
            )

            repository.updateRecipe(recipe)
        }
    }

    fun deleteRecipe(id: Int) {
        viewModelScope.launch {
            repository.deleteRecipe(id)
        }
    }
}
