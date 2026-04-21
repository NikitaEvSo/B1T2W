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
        model.allCategory += Category(
            title = "TEST1", categoryTypes = mutableListOf(
                CategoryType(
                    subtitle = "test", description = "just test", prompt = "Empty Prompt"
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