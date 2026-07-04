package com.pucetec.exam2.services

import com.pucetec.exam2.dto.EntryRequestDto
import com.pucetec.exam2.dto.ParkingSpaceDto
import com.pucetec.exam2.dto.TicketDto
import com.pucetec.exam2.entities.Ticket
import com.pucetec.exam2.exceptions.*
import com.pucetec.exam2.mappers.toDto
import com.pucetec.exam2.repositories.ParkingSpaceRepository
import com.pucetec.exam2.repositories.TicketRepository
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.time.LocalDateTime

@Service
class ParkingService(
    private val spaceRepository: ParkingSpaceRepository,
    private val ticketRepository: TicketRepository
) {
    private val logger = LoggerFactory.getLogger(ParkingService::class.java)

    @Transactional(readOnly = true)
    fun getAvailableSpaces(): List<ParkingSpaceDto> {
        logger.info("Consultando espacios de estacionamiento disponibles")
        return spaceRepository.findByIsOccupiedFalse().map { it.toDto() }
    }

    @Transactional
    fun registerEntry(request: EntryRequestDto): TicketDto {
        logger.info("Intentando registrar entrada del vehículo: ${request.licensePlate}")

        val activeTicket = ticketRepository.findByLicensePlateAndExitTimeIsNull(request.licensePlate)
        if (activeTicket.isPresent) {
            throw VehicleAlreadyParkedException(request.licensePlate)
        }

        val space = spaceRepository.findById(request.parkingSpaceCode)
            .orElseThrow { SpaceNotFoundException(request.parkingSpaceCode) }

        if (space.isOccupied) {
            throw SpaceAlreadyOccupiedException(space.code)
        }

        space.isOccupied = true
        spaceRepository.save(space)

        val ticket = Ticket(licensePlate = request.licensePlate, parkingSpace = space)
        val savedTicket = ticketRepository.save(ticket)

        logger.info("Entrada registrada con éxito Ticket ID: ${savedTicket.id}")
        return savedTicket.toDto()
    }

    @Transactional
    fun registerExit(ticketId: Long): TicketDto {
        logger.info("Intentando registrar salida para el ticket ID: $ticketId")

        val ticket = ticketRepository.findById(ticketId)
            .orElseThrow { TicketNotFoundException(ticketId) }

        if (ticket.exitTime != null) {
            throw ParkingException(org.springframework.http.HttpStatus.BAD_REQUEST, "Este ticket ya fue cerrado.")
        }

        ticket.exitTime = LocalDateTime.now()
        val space = ticket.parkingSpace
        space.isOccupied = false

        spaceRepository.save(space)
        val updatedTicket = ticketRepository.save(ticket)

        logger.info("Salida registrada para el ticket ID: $ticketId. Espacio ${space.code} liberado.")
        return updatedTicket.toDto()
    }
}