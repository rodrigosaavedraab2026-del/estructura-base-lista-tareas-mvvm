package com.example.listadetareas

data class Task(
    val id: Int,
    val title: String,
    var isCompleted: Boolean = false
)
