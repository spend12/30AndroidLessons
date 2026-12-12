
package com.example.counter

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private var counter = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val counterText = findViewById<TextView>(R.id.counterText)
        val increaseButton = findViewById<Button>(R.id.increaseButton)
        val decreaseButton = findViewById<Button>(R.id.decreaseButton)
        val resetButton = findViewById<Button>(R.id.resetButton)

        increaseButton.setOnClickListener {
            counter++
            counterText.text = counter.toString()
        }

        decreaseButton.setOnClickListener {
            counter--
            counterText.text = counter.toString()
        }

        resetButton.setOnClickListener {
            counter = 0
            counterText.text = counter.toString()
        }
    }
}
