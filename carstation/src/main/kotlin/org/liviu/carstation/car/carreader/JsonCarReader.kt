package org.liviu.carstation.car.carreader

import java.io.File
import kotlinx.serialization.json.*
import org.liviu.config.Log
import org.liviu.carstation.car.Car
import org.liviu.carstation.car.CarType
import org.liviu.carstation.car.InvalidCarException
import org.liviu.carstation.car.Passangers

class JsonCarReader(private val file: File) : CarReader {
    private val log = Log.factory.create("JsonCarReader")
    override var rejectedCount: Int = 0

    override fun readAll(): List<Car> {
        val cars = mutableListOf<Car>()
        Json.parseToJsonElement(file.readText()).jsonArray.forEachIndexed { index, element ->
            try {
                cars += parseCar(element.jsonObject, index + 1)
            } catch (e: InvalidCarException) {
                rejectedCount++
                log.error(e.message ?: "invalid car")
            }
        }
        return cars
    }

    private fun parseCar(obj: JsonObject, position: Int): Car {
        val id = (obj["id"] as? JsonPrimitive)?.intOrNull
            ?: throw InvalidCarException("car at position $position: missing or bad id")

        val type = raw(obj, "type", id)
        val passengers = raw(obj, "passengers", id)

        return Car(
            id = id,
            type = CarType.entries.firstOrNull { it.name == type }
                ?: throw InvalidCarException("car $id: unknown type $type"),
            passengers = Passangers.entries.firstOrNull { it.name == passengers }
                ?: throw InvalidCarException("car $id: unknown passengers $passengers"),
            isDining = raw(obj, "isDining", id).toBooleanStrictOrNull()
                ?: throw InvalidCarException("car $id: isDining must be true or false"),
            consumption = raw(obj, "consumption", id).toIntOrNull()
                ?: throw InvalidCarException("car $id: bad consumption")
        )

    }

    private fun raw(obj: JsonObject, key: String, id: Int): String =
        (obj[key] as? JsonPrimitive)?.contentOrNull
            ?: throw InvalidCarException("car $id: missing or null '$key'")
}