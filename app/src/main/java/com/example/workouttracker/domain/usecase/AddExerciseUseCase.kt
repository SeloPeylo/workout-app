package com.example.workouttracker.domain.usecase

import com.example.workouttracker.domain.model.Exercise
import com.example.workouttracker.domain.repository.WorkoutRepository
import javax.inject.Inject

class AddExerciseUseCase @Inject constructor(
    private val repository: WorkoutRepository
) {
    suspend operator fun invoke(exercise: Exercise) = repository.insertExercise(exercise)
}
