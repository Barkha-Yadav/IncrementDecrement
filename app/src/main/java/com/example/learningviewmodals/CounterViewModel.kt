package com.example.learningviewmodals

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class CounterViewModel: ViewModel() {

    init{
        Log.d("ViewModel", "CounterViewModel created")
    }
    var count = MutableLiveData(0)
        private set
    override fun onCleared(){
        super.onCleared()
        Log.d("ViewModel", "CounterViewModel destroyed")
    }
    fun increment(){count.value = (count.value ?: 0)+1}
    fun decrement(){count.value = (count.value ?: 0)-1}
}