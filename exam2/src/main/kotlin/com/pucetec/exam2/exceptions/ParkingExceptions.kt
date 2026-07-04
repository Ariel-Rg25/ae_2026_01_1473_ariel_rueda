package com.pucetec.exam2.exceptions

import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice

open class ParkingException(val status: HttpStatus, message: String) : RuntimeException(message)

class SpaceNotFoundException(code: String) : ParkingException(HttpStatus.NOT_FOUND, "Espacio $code no encontrado.")
class TicketNotFoundException(id: Long) : ParkingException(HttpStatus.NOT_FOUND, "Ticket con ID $id no existe.")

class VehicleAlreadyParkedException(plate: String) : ParkingException(HttpStatus.BAD_REQUEST, "El vehículo $plate ya se encuentra dentro del estacionamiento.")
class SpaceAlreadyOccupiedException(code: String) : ParkingException(HttpStatus.BAD_REQUEST, "El espacio $code ya está ocupado.")

@RestControllerAdvice
class GlobalExceptionHandler {
    @ExceptionHandler(ParkingException::class)
    fun handleParkingException(ex: ParkingException): ResponseEntity<Map<String, String>> {
        return ResponseEntity.status(ex.status).body(mapOf("error" to (ex.message ?: "Error en el sistema de estacionamiento")))
    }
}
