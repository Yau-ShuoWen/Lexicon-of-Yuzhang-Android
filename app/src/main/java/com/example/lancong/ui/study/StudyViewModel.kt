package com.example.lancong.ui.study

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class StudyViewModel: ViewModel()
{
    private val _text = MutableLiveData<String>().apply {
        value = "资料界面"
    }
    val text: LiveData<String> = _text
}