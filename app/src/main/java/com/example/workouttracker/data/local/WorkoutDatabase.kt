package com.example.workouttracker.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.workouttracker.domain.model.Exercise
import com.example.workouttracker.domain.model.Workout
import com.example.workouttracker.util.DateConverter

@Database(
    entities = [Workout::class, Exercise::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(DateConverter::class)
abstract class WorkoutDatabase : RoomDatabase() {
    abstract fun workoutDao(): WorkoutDao
}
