package com.example.idnkwtdhmp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.idnkwtdhmp.screens.ChatScreen
import com.example.idnkwtdhmp.screens.MainScreen
import com.example.idnkwtdhmp.ui.theme.IdnkwtdhmpTheme

enum class Screens() { Main, Chat }
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val model = mainViewModel(application)
        model.allCategory += listOf(Category(
            title = "💪 Здоровье", categoryTypes = mutableListOf(
                CategoryType(
                    subtitle = "Йога",
                    description = "Йога - это отличный способ улучшить своё здоровье и настроение!",
                    prompt = "Empty Prompt",
                    colorGradientStart = "#2F5AA8",
                    colorGradientEnd = "#3B6ED4"
                ), CategoryType(
                    subtitle = "Врач",
                    description = "Йога - это отличный способ улучшить своё здоровье и настроение!",
                    prompt = "Empty Prompt2",
                    colorGradientStart = "#1FA187",
                    colorGradientEnd = "#2EC4A6"
                )
            )
        ),
        Category(
            title = "🔬 Science", categoryTypes = mutableListOf(
                CategoryType(
                    subtitle = "Тренер",
                    description = "Йога - это отличный способ улучшить своё здоровье и настроение!",
                    prompt = "Empty Prompt",
                    colorGradientStart = "#D97706",
                    colorGradientEnd = "#F59E0B"

                ),
                CategoryType(
                    subtitle = "Рецепты",
                    description = "Йога - это отличный способ улучшить своё здоровье и настроение!",
                    prompt = "Empty Prompt2",
                    colorGradientStart = "#7C3AED",
                    colorGradientEnd = "#A855F7"

                )
            )
        )
        )
        enableEdgeToEdge()
        setContent {
            IdnkwtdhmpTheme {
                Navigation(model)
            }
        }
    }
}

@Composable
fun Navigation(model: mainViewModel) {
    when (model.screen) {
        Screens.Main -> {
            MainScreen(model)
        }

        Screens.Chat -> {
            ChatScreen(model)
        }

    }

}