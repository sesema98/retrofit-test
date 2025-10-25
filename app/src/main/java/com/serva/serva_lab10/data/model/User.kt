package com.serva.serva_lab10.data.model

/**
 * Modelo de datos que representa un Usuario
 * Mapeado directamente con el JSON de la API
 */
data class User(
    val id: Int,
    val name: String,
    val email: String,
    val phone: String,
    val website: String,             // 🌐 Nuevo campo
    val company: Company             // 🏢 Nuevo campo (objeto anidado)
)

/**
 * Modelo para la compañía del usuario
 */
data class Company(
    val name: String
)
