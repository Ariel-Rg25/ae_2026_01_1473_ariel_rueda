package com.pucetec.exam2.entities

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.Table

@Entity
@Table(name = "parking_spaces")
class ParkingSpace(
    @Id
    @Column(length = 10)
    val code: String, //

    @Column(nullable = false)
    var isOccupied: Boolean = false
)
