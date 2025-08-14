package com.example.workouttracker.domain.usecase

import com.example.workouttracker.domain.repository.WorkoutRepository
import javax.inject.Inject

class GetWorkoutsUseCase @Inject constructor(
    private val repository: WorkoutRepository
) {
    operator fun invoke() = repository.getWorkouts()
}
