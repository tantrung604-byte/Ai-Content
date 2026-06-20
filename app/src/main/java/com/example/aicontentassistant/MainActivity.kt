package com.example.aicontentassistant

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.aicontentassistant.core.model.Step
import com.example.aicontentassistant.ui.screens.HomeScreen
import com.example.aicontentassistant.ui.screens.ProcessScreen
import com.example.aicontentassistant.ui.screens.ResultScreen
import com.example.aicontentassistant.ui.theme.AiContentAssistantTheme
import com.example.aicontentassistant.ui.viewmodel.MainViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AiContentAssistantTheme {
                val viewModel: MainViewModel = viewModel()
                val state by viewModel.uiState.collectAsState()

                when (state.currentStep) {
                    Step.IDLE -> {
                        HomeScreen(
                            onGenerate = { topic, platforms ->
                                viewModel.generateContent(topic, platforms)
                            }
                        )
                    }
                    Step.COMPLETED -> {
                        ResultScreen(
                            state = state,
                            onRestart = { viewModel.reset() }
                        )
                    }
                    Step.ERROR -> {
                        ProcessScreen(
                            currentStep = state.currentStep,
                            error = state.error,
                            onBack = { viewModel.reset() }
                        )
                    }
                    else -> {
                        ProcessScreen(
                            currentStep = state.currentStep,
                            error = null,
                            onBack = {}
                        )
                    }
                }
            }
        }
    }
}
