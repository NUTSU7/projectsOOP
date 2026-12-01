package org.liviu.queue

class GrowingQueue<T>(initialCapacity: Int = 4) : Queue<T> {
    init { require(initialCapacity > 0) { "initialCapacity must be > 0" } }

    private var items = arrayOfNulls<Any?>(initialCapacity)
    private var head = 0
    private var count = 0

    override fun enqueue(item: T) {
        if (count == items.size) grow()
        items[(head + count) % items.size] = item
        count++
    }

    private fun grow() {
        val bigger = arrayOfNulls<Any?>(items.size * 2)
        for (i in 0 until count) bigger[i] = items[(head + i) % items.size]
        items = bigger
        head = 0
    }

    override fun dequeue(): T {
        if (isEmpty()) throw QueueEmptyException("queue is empty")
        
        val item = items[head] as T
        items[head] = null
        head = (head + 1) % items.size
        count--
        return item
    }

    override fun size(): Int = count
    override fun isEmpty(): Boolean = count == 0
}