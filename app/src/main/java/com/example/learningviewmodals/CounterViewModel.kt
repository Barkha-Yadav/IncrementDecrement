package com.example.learningviewmodals

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import java.time.YearMonth

class CounterViewModel: ViewModel() {

    init{
        Log.d("ViewModel", "CounterViewModel created")
    }
    private val _selectedMonth = MutableLiveData(YearMonth.now())
    val selectedMonth: LiveData<YearMonth> = _selectedMonth

    override fun onCleared(){
        super.onCleared()
        Log.d("ViewModel", "CounterViewModel destroyed")
    }
    fun increment(){_selectedMonth.value = (_selectedMonth.value ?: YearMonth.now()).plusMonths(1)}
    fun decrement(){_selectedMonth.value = (_selectedMonth.value ?: YearMonth.now()).minusMonths(1)}
    fun reset(){_selectedMonth.value = YearMonth.now()
    }
}