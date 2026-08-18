package com.example.miformacionctma.data


data class ActividadFormativa(
    val id: String,
    val titulo: String,
    val descripcion: String,
    val progreso: Int,
    val diasRestantes: Int,
    val prioridad: String
)