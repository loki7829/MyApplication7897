package com.example.myapplication

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Get references to views
        val button = findViewById<Button>(R.id.myButton)
        val textView = findViewById<TextView>(R.id.myTextView)

        // Set button click listener
        button.setOnClickListener {
            textView.text = "Hello, Internship Started!"
        }
    }
}
