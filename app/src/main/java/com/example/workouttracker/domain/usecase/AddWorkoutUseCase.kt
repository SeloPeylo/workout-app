package com.example.workouttracker.domain.usecase

import com.example.workouttracker.domain.model.Workout
import com.example.workouttracker.domain.repository.WorkoutRepository
import javax.inject.Inject

class AddWorkoutUseCase @Inject constructor(
    private val repository: WorkoutRepository
) {
    suspend operator fun invoke(workout: Workout) = repository.insertWorkout(workout)
}
