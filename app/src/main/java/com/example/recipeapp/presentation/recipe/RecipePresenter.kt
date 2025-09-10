package com.example.recipeapp.presentation.recipe

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.recipeapp.domain.repo.MealRepository
import kotlinx.coroutines.flow.Flow

@Composable
fun recipePresenter(
    intent: Flow<RecipeViewIntent>,
    repository: MealRepository
): RecipeViewState {
    var state by remember { mutableStateOf<RecipeViewState>(RecipeViewState.Loading) }
    LaunchedEffect(Unit) {
        intent.collect { currentIntent ->
            state = RecipeViewState.Loading
            try {
                val recipes = when(currentIntent) {
                    RecipeViewIntent.LoadRandomRecipe -> repository.getRandomRecipe()
                    is RecipeViewIntent.SearchRecipe -> repository.getSearchRecipe(currentIntent.query)
                }
                state = RecipeViewState.Success(recipes)
            } catch (e: Exception) {
                state = RecipeViewState.Error("Error fetching data $e")
            }
        }
    }
    return state
}