package org.liviu.config

import org.liviu.logger.LoggerFactory

object Log {
    lateinit var factory: LoggerFactory
        private set

    fun init(config: Config) {
        factory = LoggerFactory(config)
    }

    fun close() {
        if (::factory.isInitialized) factory.close()
    }
}