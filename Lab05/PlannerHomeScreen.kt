package com.example.studyplanner

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

data class PlannerUiState(
    val tasks: List<String> = emptyList()
)

@Composable
fun PlannerHomeScreen(
    uiState: PlannerUiState,
    onTaskClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            "Study Planner",
            style = MaterialTheme.typography.headlineMedium
        )

        uiState.tasks.forEach { title ->
            Button(
                onClick = { onTaskClick(title) }
            ) {
                Text(title)
            }
        }
    }
}

@Composable
fun PlannerHomeRoute(
    onTaskClick: (String) -> Unit
) {
    val uiState = remember {
        PlannerUiState(
            tasks = listOf(
                "Read Ch. 2",
                "Lab 5 report",
                "Review Kotlin"
            )
        )
    }

    PlannerHomeScreen(
        uiState = uiState,
        onTaskClick = onTaskClick
    )
}
