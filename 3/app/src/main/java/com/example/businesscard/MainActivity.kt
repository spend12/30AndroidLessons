package com.example.businesscard

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnSave = findViewById<Button>(R.id.btnSave)

        btnSave.setOnClickListener {
            Toast.makeText(this, R.string.msg_saved, Toast.LENGTH_SHORT).show()
        }
    }
}