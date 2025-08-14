package com.example.workouttracker.ui.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.workouttracker.domain.model.Exercise
import com.example.workouttracker.domain.model.Workout
import com.example.workouttracker.domain.usecase.AddExerciseUseCase
import com.example.workouttracker.domain.usecase.GetWorkoutAdviceUseCase
import com.example.workouttracker.domain.usecase.GetWorkoutUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.util.Date
import javax.inject.Inject

@HiltViewModel
class WorkoutDetailViewModel @Inject constructor(
    private val getWorkoutUseCase: GetWorkoutUseCase,
    private val addExerciseUseCase: AddExerciseUseCase,
    private val getWorkoutAdviceUseCase: GetWorkoutAdviceUseCase,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val workoutId: Int = savedStateHandle.get<Int>("workoutId")!!

    val workout = getWorkoutUseCase(workoutId)
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = null
        )

    private val _advice = MutableStateFlow<String?>(null)
    val advice: StateFlow<String?> = _advice

    fun addExercise(name: String, sets: Int, reps: Int, weight: Double) {
        viewModelScope.launch {
            val exercise = Exercise(
                workoutId = workoutId,
                name = name,
                sets = sets,
                reps = reps,
                weight = weight
            )
            addExerciseUseCase(exercise)
        }
    }

    fun getAdvice() {
        viewModelScope.launch {
            val workoutData = workout.value
            if (workoutData != null) {
                val prompt = "Based on the following workout, what can I do to improve?\n" +
                        "Workout: ${workoutData.workout.name}\n" +
                        "Exercises: ${workoutData.exercises.joinToString { it.name }}"
                _advice.value = getWorkoutAdviceUseCase(prompt)
            }
        }
    }
}
