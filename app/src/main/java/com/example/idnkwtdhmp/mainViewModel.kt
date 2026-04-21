package com.example.idnkwtdhmp

import android.app.Application
import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateListOf
import androidx.core.content.edit
import androidx.lifecycle.AndroidViewModel
import com.google.gson.Gson

class mainViewModel(application: Application) : AndroidViewModel(application = application) {
    private val gson = Gson()
    private val PREFS_NAME = "SAVE_PREFS"
    private val DATA_KEY = "SAVE_DATA"

    private val sharedPref = application.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    var allHistory = mutableStateListOf<History>()
    var allCategory = mutableStateListOf<Category>()

    var prompt by mutableStateOf("")
    var screen by mutableStateOf(Screens.Main)
    var curHistory by mutableStateOf<Int?>(null)

    init {
//        ClearSaves()
//        save()
        load()

    }

    fun addHistory(history: History) {
        allHistory.add(history)
        save()
    }

    fun addCategory(category: Category) {
        allCategory.add(category)
        save()
    }

    fun setPromptp(prompt: String) {
        this.prompt = prompt
    }

    fun resetPrompt() {
        this.prompt = ""
    }

    fun navigateTo(screen: Screens) {
        this.screen = screen
    }

    fun sendMessage(message: Message) {
        val index = curHistory ?: return
        if (index in allHistory.indices) {
            val history = allHistory[index]
            val updatedChatHistory = history.ChatHistory.toMutableList().apply {
                add(message)
            }
            history.lastResponse.message = message.message
            if (message.sender == Sender.User) history.message.message = message.message
            allHistory[index] = history.copy(ChatHistory = updatedChatHistory)
            save()
        }
    }

    fun setHistory(history: History) {
        curHistory = allHistory.indexOf(history)
    }

    fun save() {
        sharedPref.edit {
            val data = SaveData(allCategory.toList(), allHistory.toList())
            putString(DATA_KEY, gson.toJson(data))
        }
    }

    private fun load() {
        val json = sharedPref.getString(DATA_KEY, null)
        if (json != null) {
            try {
                val data = gson.fromJson(json, SaveData::class.java)
                allCategory.clear()
                allCategory.addAll(data.CategoryList)
                allHistory.clear()
                allHistory.addAll(data.HistoryList)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun ClearSaves() {
        val json = sharedPref.getString(DATA_KEY, null)
        if (json != null) {
            sharedPref.all.clear()
        }

    }
}
