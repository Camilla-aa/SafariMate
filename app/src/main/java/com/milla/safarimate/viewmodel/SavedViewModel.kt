package com.milla.safarimate.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel

class SavedViewModel : ViewModel() {

    // observable list
    private val _saved = mutableStateListOf<Pair<String, String>>()
    val saved: List<Pair<String, String>> = _saved

    fun save(title: String, destination: String) {
        val item = Pair(title, destination)

        if (!_saved.contains(item)) {
            _saved.add(item)
        }
    }

    fun remove(item: Pair<String, String>) {
        _saved.remove(item)
    }
}