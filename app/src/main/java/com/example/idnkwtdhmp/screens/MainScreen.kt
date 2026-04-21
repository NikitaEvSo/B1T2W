package com.example.idnkwtdhmp.screens


import android.graphics.LinearGradient
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.snapping.SnapPosition
import androidx.compose.foundation.gestures.snapping.rememberSnapFlingBehavior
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.Message
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Message
import androidx.compose.material.icons.outlined.Message
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FabPosition
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.modifier.ModifierLocalModifierNode
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.graphics.toColorInt
import com.example.idnkwtdhmp.CategoryType
import com.example.idnkwtdhmp.History
import com.example.idnkwtdhmp.Screens
import com.example.idnkwtdhmp.mainViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(model: mainViewModel) {
    val accentColor = Color(7, 211, 21, 211)
    val selectedColor =
        ButtonDefaults.buttonColors(containerColor = Color.Black, contentColor = accentColor)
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
                    .background(Color(210, 32, 32, 0)),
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
                        .padding(10.dp).clip(CircleShape).background(brush = Brush.radialGradient(listOf<Color>(accentColor,Color(
                            10,
                            189,
                            10,
                            109
                        ),), radius = 180F
                        )), elevation = FloatingActionButtonDefaults.elevation(0.dp)                     , containerColor = Color.Transparent

                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Outlined.Message,
                        contentDescription = "Добавить",
                        modifier = Modifier.size(32.dp),
                        tint = MaterialTheme.colorScheme.background.copy(0.7f)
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
                .padding(paddingValues = PaddingValues(top = innerPadding.calculateTopPadding()))
                .padding(start = 10.dp)
        ) {
            LazyColumn(Modifier.fillMaxSize()) {
                items(1) {
                    Column {
                        HistoryPanel(model)
                        Spacer(Modifier.height(10.dp))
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
    Text("Категории", fontSize = MaterialTheme.typography.headlineSmall.fontSize)
    Column {
        model.allCategory.forEach { category ->
            Text(
                category.title,
                fontSize = MaterialTheme.typography.titleLarge.fontSize,
                fontWeight = MaterialTheme.typography.titleLarge.fontWeight
            )
            Spacer(modifier = Modifier.height(10.dp))
            LazyRow {
                items(category.categoryTypes) { categoryType ->
                    CategoryCard(model, categoryType)
                    Spacer(Modifier.width(12.dp))
                }
            }
            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

@Composable
private fun HistoryPanel(model: mainViewModel) {
    Text(
        "История",
        fontSize = MaterialTheme.typography.titleLarge.fontSize,
        fontWeight = MaterialTheme.typography.titleLarge.fontWeight
    )
    val listState = rememberLazyListState()
    val flingBehavior = rememberSnapFlingBehavior(
        lazyListState = listState, snapPosition = SnapPosition.Center
    )
    LazyRow(
        state = listState, flingBehavior = flingBehavior, contentPadding = PaddingValues(
            end = 16.dp, start = 6.dp, top = 12.dp, bottom = 6.dp
        )
    ) {
        items(model.allHistory) { history ->
            HistoryItem(model, history)
            Spacer(Modifier.width(6.dp))
        }
        item() {
            Spacer(Modifier.width(50.dp))
        }
    }
    if (model.allHistory.size>1) {
        LaunchedEffect(model.allHistory.size) {
            listState.scrollToItem(model.allHistory.size - 1)
        }
    }
}

@Composable
private fun HistoryItem(
    model: mainViewModel, history: History
) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = Color.DarkGray, contentColor = Color.White
        ),
        shape = RoundedCornerShape(20),
        modifier = Modifier
            .size(height = 125.dp, width = 250.dp)
            .clickable(
                onClick = {
                    model.setHistory(history)
                    model.navigateTo(Screens.Chat)
                })
    ) {
        Column(
            Modifier
                .fillMaxSize()
                .padding(10.dp), verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column() {
                Column() {
                    Text(
                        history.message.message,
                        fontSize = MaterialTheme.typography.titleLarge.fontSize
                    )
                    /*HorizontalDivider(
                        Modifier.fillMaxWidth(), thickness = 1.dp, color = Color.White
                    )*/
                }
                Text(
                    history.lastResponse.message,
                    fontSize = MaterialTheme.typography.titleMedium.fontSize
                )
            }
            Text(
//                history.data,
                "19 июня 2023 • 21:47" ,
                fontSize = MaterialTheme.typography.labelLarge.fontSize,
                color = Color.LightGray
            )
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
        Column(
            modifier = Modifier
                .size(width = 200.dp, height = 100.dp)
                .background(brush = Brush.horizontalGradient(listOf<Color>(
                    Color(type.colorGradientStart.toColorInt()),
                    Color(type.colorGradientEnd.toColorInt())
                )))
                .padding(10.dp)

        ) {
            Text(
                type.subtitle,
                color = Color.White,
                fontSize = MaterialTheme.typography.titleLarge.fontSize
            )
            Text(
                type.description,
                color = Color.White,
                fontSize = MaterialTheme.typography.labelMedium.fontSize
            )
        }
    }
}
