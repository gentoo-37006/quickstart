package org.firstinspires.ftc.teamcode.util

import kotlin.math.ceil
import kotlin.math.max
import kotlin.math.min

/**
 * How long the opmode's loops took, kept so the slow ones are not lost in an average: the
 * middle, the 95th and 99th percentile and the longest, and how many went over two limits.
 * The limits are where the team starts looking (30 ms repeated, 50 ms at all), not FTC rules.
 *
 * It has no clock and no hardware: give it each loop's length in milliseconds. Percentiles come
 * from one-millisecond buckets, so they are right to the millisecond and adding a loop costs
 * nothing worth measuring.
 */
class LoopStats(val slowMs: Double = 30.0, val verySlowMs: Double = 50.0) {
    private val buckets = IntArray(BUCKETS + 1)
    private var worstSinceTaken = 0.0

    /** Loops counted since the last [reset]. */
    var count = 0
        private set
    /** The longest loop, in milliseconds. */
    var longest = 0.0
        private set
    /** Loops longer than [slowMs]. */
    var slow = 0
        private set
    /** Loops longer than [verySlowMs]. */
    var verySlow = 0
        private set

    fun add(ms: Double) {
        if(!ms.isFinite() || ms < 0.0) return
        count++
        longest = max(longest, ms)
        worstSinceTaken = max(worstSinceTaken, ms)
        if(ms > slowMs) slow++
        if(ms > verySlowMs) verySlow++
        buckets[min(ms.toInt(), BUCKETS)]++
    }

    /**
     * The loop length that [fraction] of the loops stayed at or under, in milliseconds: 0.95 for
     * the 95th percentile. 0 with nothing counted.
     */
    fun percentile(fraction: Double): Double {
        if(count == 0) return 0.0
        val rank = max(1, ceil(fraction.coerceIn(0.0, 1.0) * count).toInt())
        var seen = 0
        for(bucket in 0 until BUCKETS) {
            seen += buckets[bucket]
            // the bucket's upper edge, but never more than the longest loop there was
            if(seen >= rank) return min(bucket + 1.0, longest)
        }
        return longest
    }

    /**
     * The longest loop since this was last asked, then starts over. The match recording samples
     * less often than the loop runs, so this is how a single long loop still shows up in it.
     */
    fun takeWorst(): Double {
        val worst = worstSinceTaken
        worstSinceTaken = 0.0
        return worst
    }

    fun reset() {
        buckets.fill(0)
        count = 0
        longest = 0.0
        slow = 0
        verySlow = 0
        worstSinceTaken = 0.0
    }

    /** One line for the Driver Station. */
    fun summary(): String {
        if(count == 0) return "no loops yet"
        val line = "mid ${percentile(0.5).toInt()}, p95 ${percentile(0.95).toInt()}, " +
            "p99 ${percentile(0.99).toInt()}, max ${longest.toInt()} ms"
        return if(slow == 0) line else "$line; $slow over ${slowMs.toInt()} ms, $verySlow over ${verySlowMs.toInt()} ms"
    }

    private companion object {
        /** One bucket per millisecond up to this; anything longer shares the last one. */
        const val BUCKETS = 250
    }
}
