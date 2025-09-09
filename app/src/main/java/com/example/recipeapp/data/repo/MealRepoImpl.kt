package com.example.recipeapp.data.repo

import com.example.recipeapp.data.remote.Meal
import com.example.recipeapp.data.remote.MealApiService
import com.example.recipeapp.domain.repo.MealRepository
import javax.inject.Inject

class MealRepositoryImpl @Inject constructor(
    private val apiService: MealApiService
) : MealRepository {

    override suspend fun getRandomRecipe(): List<Meal> {
        return apiService.getRandomRecipe().meals
    }

    override suspend fun getSearchRecipe(query: String): List<Meal> {
        return apiService.getSearchRecipe(query).meals
    }
}