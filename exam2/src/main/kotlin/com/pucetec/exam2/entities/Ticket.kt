package com.pucetec.exam2.entities

import jakarta.persistence.*
import java.time.LocalDateTime

@Entity
@Table(name = "tickets")
class Ticket(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    @Column(name = "license_plate", nullable = false)
    val licensePlate: String,

    @Column(name = "entry_time", nullable = false)
    val entryTime: LocalDateTime = LocalDateTime.now(),

    @Column(name = "exit_time")
    var exitTime: LocalDateTime? = null,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parking_space_code", nullable = false)
    val parkingSpace: ParkingSpace
)
