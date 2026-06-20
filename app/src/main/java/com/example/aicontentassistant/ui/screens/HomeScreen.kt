package com.example.aicontentassistant.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.aicontentassistant.core.model.Platform

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onGenerate: (String, List<Platform>) -> Unit
) {
    var topic by remember { mutableStateOf("") }
    val selectedPlatforms = remember { mutableStateListOf<Platform>() }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "AI Content Assistant",
            style = MaterialTheme.typography.headlineLarge,
            color = MaterialTheme.colorScheme.primary
        )
        
        Spacer(modifier = Modifier.height(8.dp))
        
        Text(
            text = "Create professional content with ease",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.secondary
        )

        Spacer(modifier = Modifier.height(48.dp))

        OutlinedTextField(
            value = topic,
            onValueChange = { topic = it },
            label = { Text("What's on your mind?") },
            placeholder = { Text("e.g. Benefits of drinking water") },
            modifier = Modifier.fillMaxWidth(),
            shape = MaterialTheme.shapes.medium
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Target Platforms",
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.align(Alignment.Start)
        )

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Platform.values().forEach { platform ->
                FilterChip(
                    selected = selectedPlatforms.contains(platform),
                    onClick = {
                        if (selectedPlatforms.contains(platform)) {
                            selectedPlatforms.remove(platform)
                        } else {
                            selectedPlatforms.add(platform)
                        }
                    },
                    label = { Text(platform.name) }
                )
            }
        }

        Spacer(modifier = Modifier.height(48.dp))

        Button(
            onClick = { onGenerate(topic, selectedPlatforms.toList()) },
            enabled = topic.isNotBlank() && selectedPlatforms.isNotEmpty(),
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = MaterialTheme.shapes.medium
        ) {
            Text("Generate Content", style = MaterialTheme.typography.titleMedium)
        }
    }
}
