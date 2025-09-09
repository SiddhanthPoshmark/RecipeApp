package com.example.recipeapp.data.remote

import retrofit2.http.GET
import retrofit2.http.Query

interface MealApiService {
    @GET("random.php")
    suspend fun getRandomRecipe(): MealResponse

    @GET("search.php")
    suspend fun getSearchRecipe(
        @Query("s") query: String
    ): MealResponse
}