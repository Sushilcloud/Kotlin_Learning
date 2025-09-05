package com.example.radiobutton

import android.os.Bundle
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)


        val radioGroup = findViewById<RadioGroup>(R.id.radioGroup)
        val selectedOptionTextView = findViewById<TextView>(R.id.selectedOptionTextView)

        // Set listener for radio group
        radioGroup.setOnCheckedChangeListener { group, checkedId ->
            // Get the selected radio button by its ID
            val selectedRadioButton = findViewById<RadioButton>(checkedId)
            // Get the text of the selected radio button
            val selectedText = selectedRadioButton.text
            // Set the text to TextView
            selectedOptionTextView.text = "Selected: $selectedText"
        }
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}