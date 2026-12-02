package org.liviu.carstation.car.fuel

import org.liviu.config.Log
import org.liviu.carstation.car.Car
import org.liviu.carstation.car.CarType
import org.liviu.carstation.car.Stats

class ElectricStation(private val stats: Stats) : Refuelable {
    private val log = Log.factory.create("ElectricStation")

    override fun accepts(type: CarType) = type == CarType.ELECTRIC

    override fun refuel(car: Car) {
        stats.electricCars++
        log.info("Refueling electric car ${car.id}")
    }
}

class GasStation(private val stats: Stats) : Refuelable {
    private val log = Log.factory.create("GasStation")

    override fun accepts(type: CarType) = type == CarType.GAS

    override fun refuel(car: Car) {
        stats.gasCars++
        log.info("Refueling gas car ${car.id}")
    }
}