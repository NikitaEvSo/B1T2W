package com.example.idnkwtdhmp.screens


import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FabPosition
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.idnkwtdhmp.CategoryType
import com.example.idnkwtdhmp.History
import com.example.idnkwtdhmp.Screens
import com.example.idnkwtdhmp.mainViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(model: mainViewModel) {
    val selectedColor =
        ButtonDefaults.buttonColors(containerColor = Color.Black, contentColor = Color.Green)
    Scaffold(
        floatingActionButtonPosition = FabPosition.Center, topBar = {
            CenterAlignedTopAppBar(
                scrollBehavior = TopAppBarDefaults.enterAlwaysScrollBehavior(),
                expandedHeight = 20.dp,
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Black, titleContentColor = Color.White
                ),
                title = { Text("Главная") })
        },


        bottomBar = {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(36, 36, 36, 50)),
                contentAlignment = Alignment.TopCenter,
            ) {
                BottomAppBar(
                    modifier = Modifier
                        .padding(top = 36.dp)
                        .fillMaxWidth(),
                    containerColor = Color.Black,
                    contentPadding = PaddingValues(horizontal = 16.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Button(
                            colors = selectedColor, onClick = { model.navigateTo(Screens.Main) }) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Icon(Icons.Default.Home, contentDescription = "Главная")
                                Text("Главная")
                            }
                        }
                        Button(
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color.Black, contentColor = Color.Gray
                            ), onClick = { model.navigateTo(Screens.Main) }) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Icon(Icons.Default.Menu, contentDescription = "Настройки")
                                Text("Настройки")
                            }
                        }
                    }
                }
                FloatingActionButton(
                    onClick = {
                        model.addHistory(History())
                        model.navigateTo(Screens.Chat)
                    },
                    shape = CircleShape,
                    modifier = Modifier
                        .size(102.dp)
                        .clip(CircleShape)
                        .background(Color.Black)
                        .padding(10.dp),
                    containerColor = Color.Green,
                ) {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = "Добавить",
                        modifier = Modifier.size(32.dp)
                    )
                }
            }
        }, contentColor = Color.White

    ) { innerPadding ->
        Surface(
            color = Color.Black,
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black)
                .padding(innerPadding)
        ) {
            LazyColumn(Modifier.fillMaxSize()) {
                items(1) {
                    Column {
                        HistoryPanel(model)
                        CategoryPanel(model)
                        Spacer(Modifier.height(1000.dp))
                    }
                }
            }
        }
    }
}

@Composable
private fun CategoryPanel(model: mainViewModel) {
    Text("Категории")
    Column {
        model.allCategory.forEach { category ->
            Text(category.title)
            LazyRow {
                items(category.categoryTypes) { categoryType ->
                    CategoryCard(model, categoryType)
                }
            }
        }
    }
}

@Composable
private fun HistoryPanel(model: mainViewModel) {
    Text("История")
    LazyRow() {
        items(model.allHistory) {history ->
            HistoryItem(model, history)
        }
    }
}

@Composable
private fun HistoryItem(
    model: mainViewModel, history: History
) {
    Card(
        colors = CardDefaults.cardColors(containerColor = Color.DarkGray,contentColor = Color.White),
        shape = RoundedCornerShape(20),
        modifier = Modifier.defaultMinSize(minHeight = 100.dp,minWidth = 200.dp).clickable(
                onClick = {
                    model.setHistory(history)
                    model.navigateTo(Screens.Chat)
                })
    ) {
        Column(Modifier.padding(10.dp)) {
            Text(history.message.message)
            HorizontalDivider(Modifier.fillMaxWidth(), thickness = 2.dp, color = Color.White)
            Text(history.lastResponse.message)
            Text(history.data)
        }
    }
}

@Composable
private fun CategoryCard(
    model: mainViewModel, type: CategoryType
) {
    Card(onClick = {
        model.setPromptp(type.prompt)
        val history = History()
        model.addHistory(history)
        model.setHistory(history)
        model.navigateTo(Screens.Chat)
    }) {
        Column(Modifier.padding(10.dp)) {
            Text(type.subtitle)
            Text(type.description)
        }
    }
}
