package com.example.recipeapp.presentation.recipe

import com.example.recipeapp.data.remote.Meal

sealed class RecipeViewState {
    object Loading: RecipeViewState()
    data class Success(val recipes: List<Meal>): RecipeViewState()
    data class Error(val message: String): RecipeViewState()
}