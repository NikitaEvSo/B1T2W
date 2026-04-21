package com.example.idnkwtdhmp.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.outlined.Send
import androidx.compose.material.icons.outlined.Share
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldColors
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.idnkwtdhmp.Screens
import com.example.idnkwtdhmp.Message
import com.example.idnkwtdhmp.Sender
import com.example.idnkwtdhmp.mainViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChatScreen(model: mainViewModel) {
    var chatField by remember { mutableStateOf(model.prompt) }
    Scaffold(containerColor = Color.Black, contentColor = Color.White, topBar = {
        CenterAlignedTopAppBar(
            colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Color.Black, 
                titleContentColor = Color.White,
                navigationIconContentColor = Color.White
        ), title = { Text("Чат") }, navigationIcon = {
            IconButton(onClick = { model.navigateTo(Screens.Main) }) {
                Icon(Icons.Default.Clear, contentDescription = null)
            }
        })
    }, bottomBar = {
        BottomAppBar(containerColor = Color.Black) {
            TextField(
                value = chatField,
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.Black,
                    unfocusedContainerColor = Color.Black,
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White,
                    disabledContainerColor = Color.Black
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .clip(RoundedCornerShape(16)),
                onValueChange = { chatField = it },
                trailingIcon = {
                    IconButton(onClick = {
                        model.resetPrompt()
                        model.sendMessage(
                            Message(chatField, Sender.User)
                        )
                        model.sendMessage(
                            Message("Привет", Sender.Bot)
                        )
                        chatField = ""


                    }) { Icon(Icons.Outlined.Send, null) }
                })
        }
    }) { paddingValues ->
        LazyColumn(
            Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            if (model.curHistory != null) {
                items(model.allHistory[model.curHistory!!].ChatHistory) {
                    Row(
                        Modifier
                            .fillMaxWidth()
                            .background(
                                if (it.sender == Sender.User) Color(
                                    0, 0, 0, 23
                                ) else Color(
                                    64, 154, 68, 119
                                )
                            )
                            .padding(10.dp)
                    ) {
                        Icon(Icons.Default.AccountCircle, null)
                        Column {
                            Text(it.message)
                            if (it.sender == Sender.Bot) {
                                Button(
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = Color(217, 229, 220, 122),
                                        contentColor = Color(255, 255, 255, 230)
                                    ), onClick = {}) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Icon(Icons.Outlined.Share, null, tint = Color.Green)
                                        Text("Копировать")
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}