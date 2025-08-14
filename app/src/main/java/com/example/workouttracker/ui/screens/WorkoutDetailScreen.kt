package com.example.workouttracker.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.workouttracker.domain.model.Exercise
import com.example.workouttracker.ui.viewmodel.WorkoutDetailViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WorkoutDetailScreen(
    viewModel: WorkoutDetailViewModel = hiltViewModel()
) {
    val workout by viewModel.workout.collectAsState()
    val advice by viewModel.advice.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(title = { Text(workout?.workout?.name ?: "Workout") })
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding)) {
            workout?.let {
                LazyColumn(modifier = Modifier.weight(1f)) {
                    items(it.exercises) { exercise ->
                        ExerciseItem(exercise = exercise)
                    }
                }

                Button(onClick = { viewModel.getAdvice() }) {
                    Text("Get Advice")
                }

                advice?.let {
                    Text(text = it)
                }
            }
        }
    }
}

@Composable
fun ExerciseItem(exercise: Exercise) {
    Card(modifier = Modifier.padding(8.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Exercise: ${exercise.name}")
            Text("Sets: ${exercise.sets}")
            Text("Reps: ${exercise.reps}")
            Text("Weight: ${exercise.weight}")
        }
    }
}
