package com.example.recipeapp.domain.repo

import com.example.recipeapp.data.remote.Meal

interface MealRepository {
    suspend fun getRandomRecipe(): List<Meal>
    suspend fun getSearchRecipe(query: String): List<Meal>
}