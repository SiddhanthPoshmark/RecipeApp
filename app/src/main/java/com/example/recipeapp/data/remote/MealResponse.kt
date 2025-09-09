package com.example.recipeapp.data.remote


import com.squareup.moshi.Json
import kotlinx.serialization.Serializable

@Serializable
data class MealResponse(
    @field:Json("meals")
    val meals: List<Meal>
)