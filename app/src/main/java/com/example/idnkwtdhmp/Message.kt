package com.example.idnkwtdhmp

enum class Sender{User,Bot}

data class SaveData(
    val CategoryList: List<Category>,
    val HistoryList: List<History>
)
data class Message(
    var message: String = "",
    val sender: Sender = Sender.Bot
)
data class History(
    var message: Message = Message(),
    var lastResponse: Message =Message(),
    var data : String ="0.0.0 10:10",
    var ChatHistory : MutableList<Message> = mutableListOf()
)
data class Category(
    val title: String,
    val categoryTypes: MutableList<CategoryType>
)
data class CategoryType(
    val subtitle: String,
    val description: String,
    val prompt: String,
    val colorGradientStart: String = "#0000FF",
    val colorGradientEnd: String="#0000FF"
)

