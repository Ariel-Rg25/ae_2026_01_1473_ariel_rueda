package com.pucetec.exam2.controllers

import com.pucetec.exam2.dto.EntryRequestDto
import com.pucetec.exam2.dto.ParkingSpaceDto
import com.pucetec.exam2.dto.TicketDto
import com.pucetec.exam2.services.ParkingService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/parking")
class ParkingController(private val parkingService: ParkingService) {

    @GetMapping("/spaces/available")
    fun getAvailableSpaces(): ResponseEntity<List<ParkingSpaceDto>> {
        return ResponseEntity.ok(parkingService.getAvailableSpaces())
    }

    @PostMapping("/entry")
    fun registerEntry(@RequestBody request: EntryRequestDto): ResponseEntity<TicketDto> {
        return ResponseEntity.status(HttpStatus.CREATED).body(parkingService.registerEntry(request))
    }

    @PostMapping("/exit/{ticketId}")
    fun registerExit(@PathVariable ticketId: Long): ResponseEntity<TicketDto> {
        return ResponseEntity.ok(parkingService.registerExit(ticketId))
    }
}
