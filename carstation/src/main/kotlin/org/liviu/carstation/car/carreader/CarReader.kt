package org.liviu.carstation.car.carreader
import org.liviu.carstation.car.Car

interface CarReader {
    fun readAll(): List<Car>
    val rejectedCount: Int
}