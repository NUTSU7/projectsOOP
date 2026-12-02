package org.liviu.carstation.car.food

import org.liviu.carstation.car.Car
import org.liviu.carstation.car.Passangers

interface Dineable {
    fun accepts(passangers: Passangers): Boolean
    fun serveDinner(car: Car)
}