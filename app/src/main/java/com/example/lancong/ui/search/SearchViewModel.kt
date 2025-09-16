package com.example.lancong.ui.search

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class SearchViewModel : ViewModel()
{

    private val _text = MutableLiveData<String>().apply {
        value = "查找界面"
    }
    val text: LiveData<String> = _text
}