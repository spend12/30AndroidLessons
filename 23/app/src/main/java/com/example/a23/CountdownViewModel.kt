package com.example.a23

import android.os.SystemClock
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class CountdownViewModel : ViewModel() {

    private val _remaining = MutableLiveData(0L)
    val remaining: LiveData<Long> = _remaining

    private val _running = MutableLiveData(false)
    val running: LiveData<Boolean> = _running

    private val _finished = MutableLiveData(false)
    val finished: LiveData<Boolean> = _finished

    private var job: Job? = null
    private var endAt = 0L

    fun start(totalSeconds: Long) {
        if (totalSeconds <= 0) return
        if (job != null) return
        if (_finished.value == true) _finished.value = false

        _remaining.value = totalSeconds * 1000
        endAt = SystemClock.elapsedRealtime() + totalSeconds * 1000
        _running.value = true

        job = viewModelScope.launch {
            while (true) {
                val left = endAt - SystemClock.elapsedRealtime()
                if (left <= 0) {
                    _remaining.value = 0L
                    _running.value = false
                    _finished.value = true
                    break
                }
                _remaining.value = left
                delay(30)
            }
        }
    }

    fun stop() {
        job?.cancel()
        job = null
        _running.value = false
    }
}