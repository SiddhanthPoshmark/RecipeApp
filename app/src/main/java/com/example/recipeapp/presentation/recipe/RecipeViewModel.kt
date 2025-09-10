package com.example.recipeapp.presentation.recipe

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import app.cash.molecule.RecompositionMode
import app.cash.molecule.moleculeFlow
import com.example.recipeapp.domain.repo.MealRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RecipeViewModel @Inject constructor(
    private val repository: MealRepository
): ViewModel() {

    private val intent = MutableSharedFlow<RecipeViewIntent>()

    val state: StateFlow<RecipeViewState> =
        moleculeFlow(RecompositionMode.Immediate) {
            recipePresenter(intent, repository)
        }.stateIn(viewModelScope, SharingStarted.Eagerly, RecipeViewState.Loading)

    fun processIntent(intents: RecipeViewIntent) {
        viewModelScope.launch { intent.emit(intents) }
    }
}