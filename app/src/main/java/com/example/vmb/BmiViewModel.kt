package com.example.vmb

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class BmiViewModel : ViewModel() {
    var height by mutableStateOf("")
        private set

    var weight by mutableStateOf("")
        private set

    val bmi: Float
        get() {
            val h = toNumber(height)
            val w = toNumber(weight)
            return if (h > 0f && w > 0f) w / (h * h) else 0f
        }

    fun changeHeight(value: String) {
        height = value
    }

    fun changeWeight(value: String) {
        weight = value
    }

    private fun toNumber(text: String): Float =
        text.replace(',', '.').toFloatOrNull() ?: 0f
}
