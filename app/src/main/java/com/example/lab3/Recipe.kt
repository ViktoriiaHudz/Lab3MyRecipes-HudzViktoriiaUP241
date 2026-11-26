package com.example.lab3

data class Recipe(
    val id: Int,
    val name: String,
    val ingredients: String,
    val instructions: String,
    val cookingTime: Int,
    val difficulty: String
)
