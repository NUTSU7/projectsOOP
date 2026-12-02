package org.liviu.carstation.car.fuel

import org.liviu.carstation.car.Car
import org.liviu.carstation.car.CarType

interface Refuelable {
    fun accepts(type: CarType): Boolean
    fun refuel(car: Car)
}