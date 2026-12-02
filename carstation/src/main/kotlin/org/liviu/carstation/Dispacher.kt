package org.liviu.carstation

import org.liviu.config.Log
import org.liviu.carstation.car.Car

class Dispatcher(private val stations: List<CarStation>, private val serveEvery: Int) {
    private val log = Log.factory.create("Dispatcher")
    private var dispatched = 0

    init { require(serveEvery > 0) { "serveEvery must be > 0" } }

    fun dispatch(car: Car) {
        val station = findStation(car)
            ?: throw NoStationException("no station can take car ${car.id}")

        station.addCar(car)
        dispatched++
        if (dispatched % serveEvery == 0) serveAll()
    }

    fun finish() {
        serveAll()
        log.info("Finished: $dispatched cars dispatched")
    }

    private fun findStation(car: Car): CarStation? {
        for (station in stations) {
            if (!station.canServe(car)) continue
            if (station.isFull()) {
                log.warn("Station ${station.name} is full, trying the next one for car ${car.id}")
                continue
            }
            return station
        }
        return null
    }

    private fun serveAll() = stations.forEach { it.serveCars() }
}