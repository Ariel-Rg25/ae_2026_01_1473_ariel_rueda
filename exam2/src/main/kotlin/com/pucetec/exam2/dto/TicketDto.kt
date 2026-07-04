package com.pucetec.exam2.dto

data class TicketDto(
    val id: Long,
    val licensePlate: String,
    val entryTime: String,
    val exitTime: String?,
    val parkingSpaceCode: String
)
