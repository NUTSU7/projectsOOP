package org.liviu.carstation.car
import org.liviu.carstation.car.Car

interface CarReader {
    fun readAll(): List<Car>
    val rejectedCount: Int
}