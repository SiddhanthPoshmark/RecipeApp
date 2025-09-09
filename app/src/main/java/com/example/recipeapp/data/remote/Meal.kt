package com.example.recipeapp.data.remote


import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class Meal(
    @field:Json( "dateModified")
    val dateModified: String?,
    @field:Json( "idMeal")
    val idMeal: String?,
    @field:Json( "strArea")
    val strArea: String?,
    @field:Json( "strCategory")
    val strCategory: String?,
    @field:Json( "strCreativeCommonsConfirmed")
    val strCreativeCommonsConfirmed: String?,
    @field:Json( "strImageSource")
    val strImageSource: String??,
    @field:Json( "strIngredient1")
    val strIngredient1: String?,
    @field:Json( "strIngredient10")
    val strIngredient10: String?,
    @field:Json( "strIngredient11")
    val strIngredient11: String?,
    @field:Json( "strIngredient12")
    val strIngredient12: String?,
    @field:Json( "strIngredient13")
    val strIngredient13: String?,
    @field:Json( "strIngredient14")
    val strIngredient14: String?,
    @field:Json( "strIngredient15")
    val strIngredient15: String?,
    @field:Json( "strIngredient16")
    val strIngredient16: String?,
    @field:Json( "strIngredient17")
    val strIngredient17: String?,
    @field:Json( "strIngredient18")
    val strIngredient18: String?,
    @field:Json( "strIngredient19")
    val strIngredient19: String?,
    @field:Json( "strIngredient2")
    val strIngredient2: String?,
    @field:Json( "strIngredient20")
    val strIngredient20: String?,
    @field:Json( "strIngredient3")
    val strIngredient3: String?,
    @field:Json( "strIngredient4")
    val strIngredient4: String?,
    @field:Json( "strIngredient5")
    val strIngredient5: String?,
    @field:Json( "strIngredient6")
    val strIngredient6: String?,
    @field:Json( "strIngredient7")
    val strIngredient7: String?,
    @field:Json( "strIngredient8")
    val strIngredient8: String?,
    @field:Json( "strIngredient9")
    val strIngredient9: String?,
    @field:Json( "strInstructions")
    val strInstructions: String?,
    @field:Json( "strMeal")
    val strMeal: String?,
    @field:Json( "strMealAlternate")
    val strMealAlternate: String?,
    @field:Json( "strMealThumb")
    val strMealThumb: String?,
    @field:Json( "strMeasure1")
    val strMeasure1: String?,
    @field:Json( "strMeasure10")
    val strMeasure10: String?,
    @field:Json( "strMeasure11")
    val strMeasure11: String?,
    @field:Json( "strMeasure12")
    val strMeasure12: String?,
    @field:Json( "strMeasure13")
    val strMeasure13: String?,
    @field:Json( "strMeasure14")
    val strMeasure14: String?,
    @field:Json( "strMeasure15")
    val strMeasure15: String?,
    @field:Json( "strMeasure16")
    val strMeasure16: String?,
    @field:Json( "strMeasure17")
    val strMeasure17: String?,
    @field:Json( "strMeasure18")
    val strMeasure18: String?,
    @field:Json( "strMeasure19")
    val strMeasure19: String?,
    @field:Json( "strMeasure2")
    val strMeasure2: String?,
    @field:Json( "strMeasure20")
    val strMeasure20: String?,
    @field:Json( "strMeasure3")
    val strMeasure3: String?,
    @field:Json( "strMeasure4")
    val strMeasure4: String?,
    @field:Json( "strMeasure5")
    val strMeasure5: String?,
    @field:Json( "strMeasure6")
    val strMeasure6: String?,
    @field:Json( "strMeasure7")
    val strMeasure7: String?,
    @field:Json( "strMeasure8")
    val strMeasure8: String?,
    @field:Json( "strMeasure9")
    val strMeasure9: String?,
    @field:Json( "strSource")
    val strSource: String?,
    @field:Json( "strTags")
    val strTags: String?,
    @field:Json( "strYoutube")
    val strYoutube: String?
)