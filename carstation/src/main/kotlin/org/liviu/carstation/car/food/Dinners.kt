package org.liviu.carstation.car.food

import org.liviu.config.Log
import org.liviu.carstation.car.Car
import org.liviu.carstation.car.Passangers
import org.liviu.carstation.car.Stats

class PeopleDinner(private val stats: Stats) : Dineable {
    private val log = Log.factory.create("PeopleDinner")

    override fun accepts(passangers: Passangers) = passangers == Passangers.PEOPLE

    override fun serveDinner(car: Car) {
        stats.dinnersServed++
        log.info("Serving dinner to people in car ${car.id}")
    }
}

class RobotDinner(private val stats: Stats) : Dineable {
    private val log = Log.factory.create("RobotDinner")

    override fun accepts(passangers: Passangers) = passangers == Passangers.ROBOTS

    override fun serveDinner(car: Car) {
        stats.dinnersServed++
        log.info("Serving dinner to robots in car ${car.id}")
    }
}

object NoDinner : Dineable {
    override fun accepts(passangers: Passangers) = false
    override fun serveDinner(car: Car) = Unit
}