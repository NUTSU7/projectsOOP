package org.liviu.sink

import java.util.concurrent.LinkedBlockingQueue

class AsyncSink(private val inner: Sink) : Sink, AutoCloseable {
    private val stop = Any()
    private val queue = LinkedBlockingQueue<Any>()

    private val worker = Thread {
        while (true) {
            val item = queue.take()
            if (item === stop) break
            inner.write(item as String)
        }
    }.apply { start() }

    override fun write(message: String) {
        queue.put(message)
    }

    override fun close() {
        queue.put(stop)
        worker.join()
    }
}
