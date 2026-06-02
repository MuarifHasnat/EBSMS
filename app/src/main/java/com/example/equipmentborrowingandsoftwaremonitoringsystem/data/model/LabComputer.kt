package com.example.equipmentborrowingandsoftwaremonitoringsystem.data.model

data class LabComputer(
    val id: String = "",
    val institutionId: String = "",
    val roomId: String = "",
    val pcName: String = "",
    val labRoom: String = "",
    val locationNote: String = "",
    val ipAddress: String = "",
    val status: String = "Active",
    val remarks: String = "",
    val lastCheckedAt: Long = System.currentTimeMillis()
)