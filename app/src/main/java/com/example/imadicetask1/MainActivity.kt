package com.example.imadicetask1

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Connect layout
        setContentView(R.layout.activity_main)

        // Link UI elements
        val etTime = findViewById<EditText>(R.id.etTime)
        val btnShow = findViewById<Button>(R.id.btnShow)
        val tvResult = findViewById<TextView>(R.id.tvResult)
        val btnReset = findViewById<Button>(R.id.btnReset)

        // Show suggestion
        btnShow.setOnClickListener {
            val time = etTime.text.toString().lowercase()

            val message = when (time) {
                "morning" -> "Study your notes."
                "afternoon" -> "Do your assignments."
                "evening" -> "Revise your work."
                else -> "Enter morning, afternoon, or evening."
            }

            tvResult.text = message
        }

        // Reset button
        btnReset.setOnClickListener {
            etTime.text.clear()
            tvResult.text = ""
        }
    }
}