package com.example.agecalculator

import android.os.Bundle
import android.widget.EditText
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.util.Calendar

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        val etYear = findViewById<EditText>(R.id.etYear)
        val btnCalc = findViewById<Button>(R.id.btnCalc)
        val tvResult = findViewById<TextView>(R.id.tvResult)

        btnCalc.setOnClickListener {
            val birthYear = etYear.text.toString().toIntOrNull()
            val currentYear = Calendar.getInstance().get(Calendar.YEAR)

            if (birthYear == null || birthYear < 1900 || birthYear > currentYear) {
                Toast.makeText(this, "Введи правильный год рождения", Toast.LENGTH_SHORT).show()
            } else {
                val age = currentYear - birthYear
                tvResult.text = "Тебе примерно $age лет"
            }
        }
    }
}