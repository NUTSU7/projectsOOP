package org.liviu.queue

class CircularQueue<T>(private val capacity: Int) : Queue<T> {
    init { require(capacity > 0) { "capacity must be > 0" } }

    private val items = arrayOfNulls<Any?>(capacity)
    private var head = 0
    private var count = 0

    override fun enqueue(item: T) {
        if (isFull()) throw QueueFullException("queue is full (capacity $capacity)")
        items[(head + count) % capacity] = item
        count++
    }

    override fun dequeue(): T {
        if (isEmpty()) throw QueueEmptyException("queue is empty")

        val item = items[head] as T
        items[head] = null
        head = (head + 1) % capacity
        count--
        return item
    }

    override fun size(): Int = count
    override fun isEmpty(): Boolean = count == 0
    override fun isFull(): Boolean = count == capacity
}