package org.liviu.config

import java.io.File
import kotlinx.serialization.json.*

class ConfigException(msg: String) : RuntimeException(msg)

class Config(private val data: Map<String, String>) {

    companion object {
        const val CONFIG_PATH = "/Users/liviu/UTM/OOP/config.json"

        fun load(path: String = CONFIG_PATH): Config {
            val file = File(path)
            if (!file.exists()) throw ConfigException("Config file not found: $path")
            val root = Json.parseToJsonElement(file.readText()).jsonObject
            return Config(flatten(root))
        }

        private fun flatten(obj: JsonObject, prefix: String = ""): Map<String, String> =
            obj.flatMap { (key, value) ->
                val fullKey = if (prefix.isEmpty()) key else "$prefix.$key"
                when (value) {
                    is JsonObject -> flatten(value, fullKey).toList()
                    is JsonArray -> listOf(fullKey to value.joinToString(", ") { it.jsonPrimitive.content })
                    is JsonPrimitive -> listOf(fullKey to value.content)
                }
            }.toMap()
    }
    
    fun withPrefix(prefix: String): Map<String, String> =
        data.filterKeys { it.startsWith(prefix) }

    operator fun get(key: String): String? = data[key]

    fun getOr(key: String, defaultValue: String): String = data[key] ?: defaultValue
}