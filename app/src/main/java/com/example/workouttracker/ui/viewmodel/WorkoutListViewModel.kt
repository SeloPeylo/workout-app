package com.example.workouttracker.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.workouttracker.domain.usecase.GetWorkoutsUseCase
import com.example.workouttracker.domain.model.WorkoutWithExercises
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class WorkoutListViewModel @Inject constructor(
    getWorkoutsUseCase: GetWorkoutsUseCase
) : ViewModel() {

    val workouts: StateFlow<List<WorkoutWithExercises>> =
        getWorkoutsUseCase().stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )
}
