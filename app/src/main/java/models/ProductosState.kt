package com.example.productosapp

import androidx.compose.runtime.mutableStateOf

object ProductosState {
    var refreshTrigger = mutableStateOf(false)

    fun reload() {
        refreshTrigger.value = !refreshTrigger.value
    }
}
