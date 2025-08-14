package com.example.workouttracker.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.workouttracker.domain.model.WorkoutWithExercises
import com.example.workouttracker.ui.viewmodel.WorkoutListViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WorkoutListScreen(
    navController: NavController,
    viewModel: WorkoutListViewModel = hiltViewModel()
) {
    val workouts by viewModel.workouts.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Workouts") })
        }
    ) { padding ->
        LazyColumn(modifier = Modifier.padding(padding)) {
            items(workouts) { workout ->
                WorkoutItem(workout = workout) {
                    navController.navigate("workout/${workout.workout.id}")
                }
            }
        }
    }
}

@Composable
fun WorkoutItem(workout: WorkoutWithExercises, onClick: () -> Unit) {
    Card(modifier = Modifier.clickable(onClick = onClick)) {
        Text(text = workout.workout.name)
    }
}
