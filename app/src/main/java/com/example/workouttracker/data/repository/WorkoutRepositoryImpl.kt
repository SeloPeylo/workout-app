package com.example.workouttracker.data.repository

import com.example.workouttracker.data.local.WorkoutDao
import com.example.workouttracker.data.network.LlmApiService
import com.example.workouttracker.data.network.LlmRequest
import com.example.workouttracker.domain.model.Exercise
import com.example.workouttracker.domain.model.Workout
import com.example.workouttracker.domain.model.WorkoutWithExercises
import com.example.workouttracker.domain.repository.WorkoutRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class WorkoutRepositoryImpl @Inject constructor(
    private val dao: WorkoutDao,
    private val llmApiService: LlmApiService
) : WorkoutRepository {

    override fun getWorkouts(): Flow<List<WorkoutWithExercises>> {
        return dao.getAllWorkoutsWithExercises()
    }

    override fun getWorkout(id: Int): Flow<WorkoutWithExercises> {
        return dao.getWorkoutWithExercises(id)
    }

    override suspend fun insertWorkout(workout: Workout): Long {
        return dao.insertWorkout(workout)
    }

    override suspend fun insertExercise(exercise: Exercise) {
        dao.insertExercise(exercise)
    }

    override suspend fun getWorkoutAdvice(prompt: String): String {
        // In a real app, the API key should be stored securely
        val apiKey = "YOUR_API_KEY"
        val request = LlmRequest(prompt)
        val response = llmApiService.getWorkoutAdvice("Bearer $apiKey", request)
        return response.choices.firstOrNull()?.text ?: "No advice received"
    }
}
