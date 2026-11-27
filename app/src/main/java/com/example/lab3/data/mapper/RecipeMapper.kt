package com.example.lab3.data.mapper

import com.example.lab3.Recipe
import com.example.lab3.data.local.RecipeEntity

fun RecipeEntity.toRecipe(): Recipe {
    return Recipe(
        id = id,
        name = name,
        ingredients = ingredients,
        instructions = instructions,
        cookingTime = cookingTime,
        difficulty = difficulty
    )
}

fun Recipe.toEntity(): RecipeEntity {
    return RecipeEntity(
        id = id,
        name = name,
        ingredients = ingredients,
        instructions = instructions,
        cookingTime = cookingTime,
        difficulty = difficulty
    )
}
