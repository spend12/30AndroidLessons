
package com.example.hellobutton

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val textView = findViewById<TextView>(R.id.textView)
        val buttonHello = findViewById<Button>(R.id.buttonHello)
        val buttonReset = findViewById<Button>(R.id.buttonReset)

        buttonHello.setOnClickListener {
            textView.text = "Привет, Android!"
            Toast.makeText(this, "Кнопка нажата!", Toast.LENGTH_SHORT).show()
        }

        buttonReset.setOnClickListener {
            textView.text = "Привет!"
        }
    }
}
