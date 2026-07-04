package com.pucetec.exam2.mappers

import com.pucetec.exam2.dto.ParkingSpaceDto
import com.pucetec.exam2.dto.TicketDto
import com.pucetec.exam2.entities.ParkingSpace
import com.pucetec.exam2.entities.Ticket
import java.time.format.DateTimeFormatter

fun ParkingSpace.toDto() = ParkingSpaceDto(
    code = this.code,
    isOccupied = this.isOccupied
)

fun Ticket.toDto() = TicketDto(
    id = this.id ?: throw IllegalStateException("Ticket ID no puede ser nulo"),
    licensePlate = this.licensePlate,
    entryTime = this.entryTime.format(DateTimeFormatter.ISO_LOCAL_DATE_TIME),
    exitTime = this.exitTime?.format(DateTimeFormatter.ISO_LOCAL_DATE_TIME),
    parkingSpaceCode = this.parkingSpace.code
)
