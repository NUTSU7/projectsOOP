package org.liviu.carstation.car

import kotlinx.serialization.Serializable

enum class CarType {
    ELECTRIC,
    GAS
}

enum class Passangers {
    PEOPLE,
    ROBOTS
}

class InvalidCarException(message: String) : RuntimeException(message)

@Serializable
data class Car(
    val id: Int,
    val type: CarType,
    val passengers: Passangers,
    val isDining: Boolean,
    val consumption: Int
)