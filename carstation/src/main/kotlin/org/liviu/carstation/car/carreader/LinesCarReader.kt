package org.liviu.carstation.car.carreader

import org.liviu.carstation.car.Car
import org.liviu.carstation.car.CarType
import org.liviu.carstation.car.InvalidCarException
import org.liviu.carstation.car.Passangers
import org.liviu.config.Log
import java.io.File
import kotlin.collections.plusAssign

class LinesCarReader(private val file: File) : CarReader {
    private val log = Log.factory.create("LinesCarReader")
    override var rejectedCount = 0
        private set

    override fun readAll(): List<Car> {
        val cars = mutableListOf<Car>()
        file.readLines().forEachIndexed { index, line ->
            if (line.isBlank()) return@forEachIndexed
            try {
                cars += parseLine(line, index + 1)
            } catch (e: InvalidCarException) {
                rejectedCount++
                log.error(e.message ?: "invalid car")
            }
        }
        return cars
    }

    private fun parseLine(line: String, lineNumber: Int): Car {
        val f = line.trim().split(Regex("\\s+"))
        if (f.size != 5) throw InvalidCarException("line $lineNumber: expected 5 fields, got ${f.size}")

        val id = f[0].toIntOrNull() ?: throw InvalidCarException("line $lineNumber: bad id '${f[0]}'")

        return Car(
            id = id,
            type = CarType.entries.firstOrNull { it.name == f[1] }
                ?: throw InvalidCarException("car $id: unknown type ${f[1]}"),
            passengers = Passangers.entries.firstOrNull { it.name == f[2] }
                ?: throw InvalidCarException("car $id: unknown passengers ${f[2]}"),
            isDining = f[3].toBooleanStrictOrNull()
                ?: throw InvalidCarException("car $id: isDining must be true or false"),
            consumption = f[4].toIntOrNull()
                ?: throw InvalidCarException("car $id: bad consumption '${f[4]}'")
        )
    }
}