package org.liviu.carstation

import org.liviu.config.ConfigException
import org.liviu.queue.*
import org.liviu.carstation.car.Stats
import org.liviu.carstation.car.fuel.*
import org.liviu.carstation.car.food.*
import org.liviu.carstation.car.Car

class StationFactory(private val stats: Stats) {

    fun create(line: String): CarStation {
        val (rawName, spec) = line.split("=", limit = 2).takeIf { it.size == 2 }
            ?: throw ConfigException("station line needs 'name = ...': $line")
        val name = rawName.trim()

        val parts = spec.trim().split(Regex("\\s+"))
        if (parts.size !in 3..4) {
            throw ConfigException("station.$name: expected 'fuel restaurant queue [capacity]'")
        }
        val (fuel, restaurant, queueType) = parts
        val capacity = parts.getOrNull(3)?.toIntOrNull()

        return CarStation(
            name = name,
            queue = createQueue(name, queueType, capacity),
            fuel = createFuel(name, fuel),
            dining = createDining(name, restaurant)
        )
    }

    private fun createFuel(station: String, fuel: String): Refuelable = when (fuel) {
        "ELECTRIC" -> ElectricStation(stats)
        "GAS"      -> GasStation(stats)
        else       -> throw ConfigException("station.$station: unknown fuel '$fuel'")
    }

    private fun createDining(station: String, restaurant: String): Dineable = when (restaurant) {
        "PEOPLE" -> PeopleDinner(stats)
        "ROBOTS" -> RobotDinner(stats)
        "NONE"   -> NoDinner
        else     -> throw ConfigException("station.$station: unknown restaurant '$restaurant'")
    }

    private fun createQueue(station: String, type: String, capacity: Int?): Queue<Car> = when (type) {
        "circular" -> CircularQueue(positive(station, capacity))
        "array"    -> GrowingQueue(positive(station, capacity))
        "linked"   -> LinkedQueue()
        else       -> throw ConfigException("station.$station: unknown queue type '$type'")
    }

    private fun positive(station: String, capacity: Int?): Int =
        capacity?.takeIf { it > 0 }
            ?: throw ConfigException("station.$station: needs a positive capacity")
}