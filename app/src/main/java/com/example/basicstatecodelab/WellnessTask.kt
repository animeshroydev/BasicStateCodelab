package com.example.basicstatecodelab

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

data class WellnessTask(
    val id: Int,
    val label: String
)

fun getWellnessTasks() = List(30) { i -> WellnessTask(i, "Task # $i") }