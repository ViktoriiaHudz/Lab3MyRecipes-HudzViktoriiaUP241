package com.example.lab3.data.repository

import com.example.lab3.Recipe
import com.example.lab3.data.local.RecipeDao
import com.example.lab3.data.mapper.toEntity
import com.example.lab3.data.mapper.toRecipe
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class RecipeRepository(
    private val recipeDao: RecipeDao
) {

    val recipes: Flow<List<Recipe>> =
        recipeDao.getAllRecipes().map { entities ->
            entities.map { it.toRecipe() }
        }

    fun getRecipeById(id: Int): Flow<Recipe?> {
        return recipeDao.getRecipeById(id).map { entity ->
            entity?.toRecipe()
        }
    }

    suspend fun addRecipe(recipe: Recipe) {
        recipeDao.insertRecipe(recipe.toEntity())
    }

    suspend fun updateRecipe(recipe: Recipe) {
        recipeDao.updateRecipe(recipe.toEntity())
    }

    suspend fun deleteRecipe(id: Int) {
        recipeDao.deleteRecipeById(id)
    }
}
