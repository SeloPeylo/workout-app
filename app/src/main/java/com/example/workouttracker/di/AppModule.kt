package com.example.workouttracker.di

import android.content.Context
import androidx.room.Room
import com.example.workouttracker.data.local.WorkoutDatabase
import com.example.workouttracker.data.network.LlmApiService
import com.example.workouttracker.data.repository.WorkoutRepositoryImpl
import com.example.workouttracker.domain.repository.WorkoutRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideWorkoutDatabase(@ApplicationContext context: Context): WorkoutDatabase {
        return Room.databaseBuilder(
            context,
            WorkoutDatabase::class.java,
            "workout_db"
        ).build()
    }

    @Provides
    @Singleton
    fun provideWorkoutDao(db: WorkoutDatabase) = db.workoutDao()

    @Provides
    @Singleton
    fun provideLlmApiService(): LlmApiService {
        return Retrofit.Builder()
            .baseUrl(LlmApiService.BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(LlmApiService::class.java)
    }

    @Provides
    @Singleton
    fun provideWorkoutRepository(
        dao: com.example.workouttracker.data.local.WorkoutDao,
        llmApiService: LlmApiService
    ): WorkoutRepository {
        return WorkoutRepositoryImpl(dao, llmApiService)
    }
}
