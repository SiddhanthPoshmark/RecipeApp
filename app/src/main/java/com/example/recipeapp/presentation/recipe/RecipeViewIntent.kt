package com.example.recipeapp.presentation.recipe

sealed class RecipeViewIntent {
    object LoadRandomRecipe: RecipeViewIntent()
    data class SearchRecipe(val query: String): RecipeViewIntent()
}