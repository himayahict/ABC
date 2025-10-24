package com.example.himaya_08


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val tasks = remember { mutableStateListOf<String>() }
            val navController = rememberNavController()

            NavHost(
                navController = navController,
                startDestination = "task_list"
            ) {
                composable("task_list") {
                    TaskListScreen(
                        tasks = tasks,
                        onAddTask = { navController.navigate("create_task") }
                    )
                }

                composable("create_task") {
                    CreateTaskScreen(
                        onSaveTask = { newTask ->
                            if (newTask.isNotBlank()) {
                                tasks.add(newTask)
                            }
                            navController.popBackStack()
                        },
                        onBack = { navController.popBackStack() }
                    )
                }
            }
        }
    }
}