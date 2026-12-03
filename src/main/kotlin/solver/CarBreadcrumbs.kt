package solver

import model.CarPosition
import model.Cars
import model.Direction

class CarBreadcrumbs private constructor(
    private val columns: Int,
    private val wordCount: Int,
    private val breadcrumbs: Array<LongArray?>,
) {
    constructor(cars: Cars, rows: Int, columns: Int) : this(
        columns,
        (rows * columns * directionCount + Long.SIZE_BITS - 1) / Long.SIZE_BITS,
        arrayOfNulls(cars.count { !it.isTrolley }),
    ) {
        for (car in cars) {
            if (car.isTrolley) continue
            val bitIndex = bitIndex(car.position)
            breadcrumbs[car.number - 1] = LongArray(wordCount).apply {
                this[bitIndex / Long.SIZE_BITS] = bitMask(bitIndex)
            }
        }
    }

    fun plus(carNumber: Int, position: CarPosition): CarBreadcrumbs {
        val carIndex = carNumber - 1
        val bitIndex = bitIndex(position)
        val wordIndex = bitIndex / Long.SIZE_BITS
        val mask = bitMask(bitIndex)
        val visited = breadcrumbs[carIndex]
        if (visited != null && (visited[wordIndex] and mask) != 0L) return this

        // DFS branches can share the unchanged cars' histories.
        val updated = visited?.copyOf() ?: LongArray(wordCount)
        updated[wordIndex] = updated[wordIndex] or mask
        return CarBreadcrumbs(columns, wordCount, breadcrumbs.copyOf().apply {
            this[carIndex] = updated
        })
    }

    fun reset(carNumber: Int): CarBreadcrumbs {
        val carIndex = carNumber - 1
        if (breadcrumbs[carIndex] == null) return this
        return CarBreadcrumbs(columns, wordCount, breadcrumbs.copyOf().apply {
            this[carIndex] = null
        })
    }

    fun contains(carNumber: Int, position: CarPosition): Boolean {
        val visited = breadcrumbs[carNumber - 1] ?: return false
        val bitIndex = bitIndex(position)
        return (visited[bitIndex / Long.SIZE_BITS] and bitMask(bitIndex)) != 0L
    }

    private fun bitIndex(position: CarPosition): Int =
        (position.row * columns + position.column) * directionCount + position.direction.ordinal

    private companion object {
        val directionCount = Direction.entries.size

        fun bitMask(bitIndex: Int): Long = 1L shl (bitIndex % Long.SIZE_BITS)
    }
}
