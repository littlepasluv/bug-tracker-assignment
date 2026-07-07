package com.uopeople.bugtracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.uopeople.bugtracker.ui.theme.BugTrackerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Sample data to demonstrate usage of BugTicket
        val sampleBug = BugTicket(
            title = "App Crashing on Startup",
            description = "The app crashes immediately when opened.",
        )

        setContent {
            BugTrackerTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background,
                ) {
                    BugList(listOf(sampleBug))
                }
            }
        }
    }
}

@Composable
fun BugList(bugs: List<BugTicket>) {
    Column(modifier = Modifier.padding(16.dp)) {
        Text(
            text = "Bug Tickets",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 8.dp),
        )
        bugs.forEach { bug ->
            Text(
                text = "• ${bug.title} [${bug.status}]",
                style = MaterialTheme.typography.bodyLarge,
            )
        }
    }
}