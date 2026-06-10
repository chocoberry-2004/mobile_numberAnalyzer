package com.example.numberanalyzeroop

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Connect XML elements
        val etNumber = findViewById<EditText>(R.id.etNumber)
        val etText = findViewById<EditText>(R.id.etText)
        val btnAnalyzeNumber = findViewById<Button>(R.id.btnAnalyzeNumber)
        val btnAnalyzeText = findViewById<Button>(R.id.btnAnalyzeText)
        val tvResult = findViewById<TextView>(R.id.tvResult)

        // =============================================
        // NUMBER ANALYSIS
        // =============================================
        btnAnalyzeNumber.setOnClickListener {
            val inputText = etNumber.text.toString()

            if (!isValidInput(inputText)) {
                showToast("Please enter a number!")
                return@setOnClickListener
            }

            val number = inputText.toInt()

            // Create NumberAnalyzer (implements Exportable)
            val analyzer: Exportable = NumberAnalyzer(number)

            // Show SHORT summary at top, then DETAILED report below
            val result = """
                📝 Quick Summary:
                ${analyzer.getShortSummary()}
                
                ${analyzer.getDetailedReport()}
            """.trimIndent()

            tvResult.text = result
        }

        // =============================================
        // TEXT ANALYSIS
        // =============================================
        btnAnalyzeText.setOnClickListener {
            val inputText = etText.text.toString()

            if (inputText.isEmpty()) {
                showToast("Please enter some text!")
                return@setOnClickListener
            }

            // Create TextAnalyzer (also implements Exportable)
            val analyzer: Exportable = TextAnalyzer(inputText)

            // Same code structure — different results!
            val result = """
                📝 Quick Summary:
                ${analyzer.getShortSummary()}
                
                ${analyzer.getDetailedReport()}
            """.trimIndent()

            tvResult.text = result
        }
    }

    private fun isValidInput(input: String): Boolean {
        return input.isNotEmpty() && input.toIntOrNull() != null
    }

    private fun showToast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}