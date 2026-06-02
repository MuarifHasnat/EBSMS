package com.example.equipmentborrowingandsoftwaremonitoringsystem.data.model

data class AppUser(
    val id: String = "",
    val name: String = "",
    val email: String = "",
    val role: String = "", // admin, student, superadmin
    val institutionId: String = ""
)
