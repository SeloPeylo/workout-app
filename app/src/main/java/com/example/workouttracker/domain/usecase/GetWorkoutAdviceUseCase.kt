package com.example.workouttracker.domain.usecase

import com.example.workouttracker.domain.repository.WorkoutRepository
import javax.inject.Inject

class GetWorkoutAdviceUseCase @Inject constructor(
    private val repository: WorkoutRepository
) {
    suspend operator fun invoke(prompt: String) = repository.getWorkoutAdvice(prompt)
}
