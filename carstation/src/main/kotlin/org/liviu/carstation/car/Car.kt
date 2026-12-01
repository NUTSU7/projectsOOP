package org.liviu.carstation.car

import kotlinx.serialization.Serializable

enum class CarType {
    ELECTRIC,
    GAS
}

enum class passangers {
    PEOPLE,
    ROBOTS
}

@Serializable
data class Car(
    val id: Int,
    val type: FuelType,
    val passengers: PassengerType,
    val isDining: Boolean,
    val consumption: Int
)