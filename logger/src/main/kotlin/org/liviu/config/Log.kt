package org.liviu.config

import org.liviu.logger.LoggerFactory

object Log {
    val factory: LoggerFactory by lazy { LoggerFactory(Config.load()) }
}