package com.example.aicontentassistant.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.aicontentassistant.core.model.Step

@Composable
fun ProcessScreen(
    currentStep: Step,
    error: String?,
    onBack: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        if (error != null) {
            Text("Oops! Something went wrong", style = MaterialTheme.typography.headlineSmall, color = MaterialTheme.colorScheme.error)
            Spacer(modifier = Modifier.height(8.dp))
            Text(error, style = MaterialTheme.typography.bodyMedium)
            Spacer(modifier = Modifier.height(24.dp))
            Button(onClick = onBack) { Text("Go Back") }
        } else {
            Text("AI is working...", style = MaterialTheme.typography.headlineMedium)
            Spacer(modifier = Modifier.height(48.dp))
            
            StepItem("Researching Topic", Step.RESEARCHING, currentStep)
            StepConnector()
            StepItem("Creating Persona", Step.CREATING_PERSONA, currentStep)
            StepConnector()
            StepItem("Drafting Story", Step.STORYTELLING, currentStep)
            StepConnector()
            StepItem("Finalizing Content", Step.GENERATING_PLATFORM_CONTENT, currentStep)
        }
    }
}

@Composable
fun StepItem(label: String, step: Step, currentStep: Step) {
    val isCompleted = currentStep.ordinal > step.ordinal
    val isActive = currentStep == step
    
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.fillMaxWidth().padding(horizontal = 32.dp)
    ) {
        Box(
            modifier = Modifier
                .size(32.dp)
                .clip(CircleShape)
                .background(
                    when {
                        isCompleted -> MaterialTheme.colorScheme.tertiary
                        isActive -> MaterialTheme.colorScheme.primary
                        else -> MaterialTheme.colorScheme.surfaceVariant
                    }
                ),
            contentAlignment = Alignment.Center
        ) {
            if (isCompleted) {
                Icon(Icons.Default.Check, contentDescription = null, tint = Color.White, modifier = Modifier.size(16.dp))
            } else if (isActive) {
                CircularProgressIndicator(modifier = Modifier.size(16.dp), strokeWidth = 2.dp, color = Color.White)
            }
        }
        
        Spacer(modifier = Modifier.width(16.dp))
        
        Text(
            text = label,
            style = MaterialTheme.typography.titleMedium,
            color = if (isActive) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
fun StepConnector() {
    Box(
        modifier = Modifier
            .padding(start = 48.dp)
            .width(2.dp)
            .height(24.dp)
            .background(MaterialTheme.colorScheme.surfaceVariant)
    )
}
