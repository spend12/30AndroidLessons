package com.example.a14

import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.a14.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    companion object {
        private const val TAG = "Lifecycle"
        private const val KEY_COUNTER = "counter"
        private const val KEY_LOG = "log"
    }

    private lateinit var binding: ActivityMainBinding
    private var counter = 0
    private val logLines = mutableListOf<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // ★ Задание со звёздочкой: восстанавливаем счётчик и лог после поворота
        counter = savedInstanceState?.getInt(KEY_COUNTER, 0) ?: 0
        savedInstanceState?.getStringArrayList(KEY_LOG)?.let {
            logLines.clear()
            logLines.addAll(it)
        }

        binding.tvCounter.text = "Нажатий: $counter"
        renderLog()

        binding.btnCount.setOnClickListener {
            counter++
            binding.tvCounter.text = "Нажатий: $counter"
        }

        addLog("onCreate")
    }

    override fun onStart() {
        super.onStart()
        addLog("onStart")
    }

    override fun onResume() {
        super.onResume()
        addLog("onResume")
    }

    override fun onPause() {
        super.onPause()
        addLog("onPause")
    }

    override fun onStop() {
        super.onStop()
        addLog("onStop")
    }

    override fun onDestroy() {
        super.onDestroy()
        addLog("onDestroy")
    }

    // ★ Сохраняем счётчик и список событий перед возможным уничтожением
    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt(KEY_COUNTER, counter)
        outState.putStringArrayList(KEY_LOG, ArrayList(logLines))
        addLog("onSaveInstanceState")
    }

    private fun addLog(event: String) {
        Log.d(TAG, event)
        logLines.add(event)
        renderLog()
    }

    private fun renderLog() {
        binding.tvLog.text = logLines.joinToString("\n")
    }
}