package com.example.workouttracker.domain.repository

import com.example.workouttracker.domain.model.Exercise
import com.example.workouttracker.domain.model.Workout
import com.example.workouttracker.domain.model.WorkoutWithExercises
import kotlinx.coroutines.flow.Flow

interface WorkoutRepository {

    fun getWorkouts(): Flow<List<WorkoutWithExercises>>

    fun getWorkout(id: Int): Flow<WorkoutWithExercises>

    suspend fun insertWorkout(workout: Workout): Long

    suspend fun insertExercise(exercise: Exercise)

    suspend fun getWorkoutAdvice(prompt: String): String
}
