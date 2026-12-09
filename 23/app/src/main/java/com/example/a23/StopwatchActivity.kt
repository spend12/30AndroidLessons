package com.example.a23

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.a23.databinding.ActivityStopwatchBinding

class StopwatchActivity : AppCompatActivity() {

    private lateinit var binding: ActivityStopwatchBinding
    private val viewModel: StopwatchViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityStopwatchBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        viewModel.time.observe(this) { millis ->
            binding.tvTime.text = formatTime(millis)
        }

        viewModel.running.observe(this) { isRunning ->
            binding.btnStartPause.text =
                getString(if (isRunning) R.string.btn_pause else R.string.btn_start)
            binding.btnLap.isEnabled = isRunning
        }

        viewModel.laps.observe(this) { laps ->
            binding.tvLaps.text = laps.reversed().joinToString("\n")
        }

        viewModel.bestLap.observe(this) { best ->
            if (best == null) {
                binding.tvBestLap.visibility = View.GONE
            } else {
                binding.tvBestLap.visibility = View.VISIBLE
                binding.tvBestLap.text = "Лучший круг: ${formatTime(best)}"
            }
        }

        binding.btnStartPause.setOnClickListener {
            if (viewModel.running.value == true) viewModel.pause() else viewModel.start()
        }
        binding.btnLap.setOnClickListener { viewModel.lap() }
        binding.btnReset.setOnClickListener { viewModel.reset() }

        // Переключение на таймер
        binding.btnToTimer.setOnClickListener {
            startActivity(Intent(this, CountdownActivity::class.java))
        }
    }
}