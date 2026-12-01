package org.liviu.queue

class LinkedQueue<T> : Queue<T> {
    private class Node<T>(val value: T, var next: Node<T>? = null)

    private var head: Node<T>? = null
    private var tail: Node<T>? = null
    private var count = 0

    override fun enqueue(item: T) {
        val node = Node(item)
        val last = tail
        if (last == null) head = node else last.next = node
        tail = node
        count++
    }

    override fun dequeue(): T {
        val first = head ?: throw QueueEmptyException("queue is empty")
        head = first.next
        if (head == null) tail = null
        count--
        return first.value
    }

    override fun size(): Int = count
    override fun isEmpty(): Boolean = count == 0
}