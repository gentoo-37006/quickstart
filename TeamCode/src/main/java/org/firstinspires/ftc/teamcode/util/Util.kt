package org.firstinspires.ftc.teamcode.util

import gentoo.myrelib.math.normalizeAngle
import kotlin.math.abs
import kotlin.math.atan2
import kotlin.math.hypot
import kotlin.math.pow
import kotlin.math.sign

/**
 * View the graph here: [https://www.desmos.com/calculator/icxujwc2t2](https://www.desmos.com/calculator/icxujwc2t2)
 */
private const val MIN_POWER = 0.05
private const val CURVE_BASE = 16.7
private const val DEAD_ZONE = 0.1

fun smooth(n: Double): Double {
    if(abs(n) <= DEAD_ZONE || n == 0.0) return 0.0
    val sign = sign(n)
    val normalizedValue = (abs(n) - DEAD_ZONE) / (1 - DEAD_ZONE)
    val curve = CURVE_BASE.pow(normalizedValue - 1) * normalizedValue
    return sign * (MIN_POWER + (1 - MIN_POWER) * curve)
}

fun stickHeading(
    stickX: Double,
    stickY: Double,
    forwardHeading: Double,
): Double? {
    if(!stickX.isFinite() || !stickY.isFinite() ||
        hypot(stickX, stickY) <= DEAD_ZONE
    ) return null
    return normalizeAngle(forwardHeading + Math.toDegrees(atan2(stickX, -stickY)))
}

fun Double.round(round: Int): String {
    return "%.${round}f".format(this)
}