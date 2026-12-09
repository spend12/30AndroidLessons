package com.example.a23

import android.os.SystemClock
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.map
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class StopwatchViewModel : ViewModel() {

    private val _time = MutableLiveData(0L)
    private val _running = MutableLiveData(false)
    private val _laps = MutableLiveData<List<String>>(emptyList())
    private val _lapDurations = MutableLiveData<List<Long>>(emptyList())

    val time: LiveData<Long> = _time
    val running: LiveData<Boolean> = _running
    val laps: LiveData<List<String>> = _laps
    val bestLap: LiveData<Long?> = _lapDurations.map { it.minOrNull() }

    private var job: Job? = null
    private var startedAt = 0L
    private var accumulated = 0L
    private var lastLapTime = 0L

    fun start() {
        if (job != null) return
        startedAt = SystemClock.elapsedRealtime()
        _running.value = true
        job = viewModelScope.launch {
            while (true) {
                _time.value = accumulated + (SystemClock.elapsedRealtime() - startedAt)
                delay(30)
            }
        }
    }

    fun pause() {
        if (job == null) return
        job?.cancel()
        job = null
        accumulated += SystemClock.elapsedRealtime() - startedAt
        _time.value = accumulated
        _running.value = false
    }

    fun reset() {
        job?.cancel()
        job = null
        accumulated = 0L
        lastLapTime = 0L
        _time.value = 0L
        _running.value = false
        _laps.value = emptyList()
        _lapDurations.value = emptyList()
    }

    fun lap() {
        val current = _time.value ?: 0L
        val duration = current - lastLapTime
        lastLapTime = current

        val oldLaps = _laps.value ?: emptyList()
        _laps.value = oldLaps + "Круг ${oldLaps.size + 1}: ${formatTime(current)}"

        val oldDurations = _lapDurations.value ?: emptyList()
        _lapDurations.value = oldDurations + duration
    }
}