package org.liviu.carstation

import org.liviu.config.Log
import org.liviu.queue.Queue
import org.liviu.carstation.car.Car
import org.liviu.carstation.car.fuel.Refuelable
import org.liviu.carstation.car.food.Dineable

class NoStationException(message: String) : RuntimeException(message)

class CarStation(
    val name: String,
    private val queue: Queue<Car>,
    private val fuel: Refuelable,
    private val dining: Dineable
) {
    private val log = Log.factory.create("CarStation")

    fun canServe(car: Car): Boolean =
        fuel.accepts(car.type) && (!car.isDining || dining.accepts(car.passengers))

    fun addCar(car: Car) {
        queue.enqueue(car)
    }

    fun serveCars() {
        while (!queue.isEmpty()) {
            val car = queue.dequeue()
            if (car.isDining) dining.serveDinner(car)
            fuel.refuel(car)
        }
        log.info("Station $name: all cars served")
    }
    
    fun isFull(): Boolean = queue.isFull()
}