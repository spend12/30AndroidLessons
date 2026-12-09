package com.example.a23

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.a23.databinding.ActivityCountdownBinding

class CountdownActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCountdownBinding
    private val viewModel: CountdownViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityCountdownBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        viewModel.remaining.observe(this) { millis ->
            binding.tvTime.text = formatTime(millis)
        }

        viewModel.running.observe(this) { isRunning ->
            binding.btnStart.isEnabled = !isRunning
            binding.btnStop.isEnabled = isRunning
            binding.etSeconds.isEnabled = !isRunning
        }

        viewModel.finished.observe(this) { done ->
            if (done) {
                Toast.makeText(this, R.string.time_up, Toast.LENGTH_SHORT).show()
            }
        }

        binding.btnStart.setOnClickListener {
            val seconds = binding.etSeconds.text.toString().toLongOrNull() ?: 0L
            viewModel.start(seconds)
        }
        binding.btnStop.setOnClickListener { viewModel.stop() }
        binding.btnToStopwatch.setOnClickListener {
            startActivity(Intent(this, StopwatchActivity::class.java))
        }
    }
}