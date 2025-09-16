package com.example.lancong.ui.pronunciation

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class PronunciationViewModel : ViewModel()
{

    private val _text = MutableLiveData<String>().apply {
        value = "发音界面"
    }
    val text: LiveData<String> = _text
}