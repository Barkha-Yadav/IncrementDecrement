package com.example.learningviewmodals

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.ImageButton
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.time.format.DateTimeFormatter

class MainActivity : AppCompatActivity() {
    // by viewModels() is the kotlin property **delegate**
    private val viewModel: CounterViewModel by viewModels()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

//        var count = 0
//        val leftButtonClick = findViewById<ImageButton>(R.id.leftButton)
//        val counterValue = findViewById<TextView>(R.id.counter)
//        val rightButtonClick = findViewById<ImageButton>(R.id.rightButton)
//        counterValue.text = count.toString()
//        leftButtonClick.setOnClickListener {
//            count--
//            counterValue.text=count.toString()
//        }
//        rightButtonClick.setOnClickListener {
//            count++
//            counterValue.text=count.toString()
//        }

//        val leftButtonClick = findViewById<ImageButton>(R.id.leftButton)
//        val counterValue = findViewById<TextView>(R.id.counter)
//        val rightButtonClick = findViewById<ImageButton>(R.id.rightButton)
//        counterValue.text = viewModel.count.toString()
//        leftButtonClick.setOnClickListener {
//            viewModel.decrement()
//            counterValue.text = viewModel.count.toString()
//        }
//        rightButtonClick.setOnClickListener {
//            viewModel.increment()
//            counterValue.text = viewModel.count.toString()
//        }

        val leftButtonClick = findViewById<ImageButton>(R.id.leftButton)
        val counterValue = findViewById<TextView>(R.id.counter)
        val rightButtonClick = findViewById<ImageButton>(R.id.rightButton)
        val resetButton = findViewById<Button>(R.id.resetButton)
        viewModel.selectedMonth.observe(this){ value->
            val formatter = DateTimeFormatter.ofPattern("MMMM yyyy")
            counterValue.text = value.format(formatter)
        }
        leftButtonClick.setOnClickListener{
            viewModel.decrement()
        }
        rightButtonClick.setOnClickListener{
            viewModel.increment()
        }
        resetButton.setOnClickListener{
            viewModel.reset()
        }
    }

    override fun onStart(){
        super.onStart()
        Log.d("ViewModel", "onStart mainActivity called")
    }
    override fun onResume(){
        super.onResume()
        Log.d("ViewModel", "onResume mainActivity called")
    }
    override fun onPause(){
        super.onPause()
        Log.d("ViewModel", "onPause mainActivity called")
    }
    override fun onStop(){
        super.onStop()
        Log.d("ViewModel", "onStop mainActivity called")
    }
    override fun onDestroy(){
        super.onDestroy()
        Log.d("ViewModel", "onDestroy mainActivity called")
    }
}