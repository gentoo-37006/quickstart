package org.firstinspires.ftc.teamcode.util

import gentoo.myrelib.input.GamepadTriggers
import gentoo.myrelib.math.normalizeAngle
import kotlin.math.abs
import kotlin.math.atan2
import kotlin.math.hypot
import kotlin.math.sign

object Forward {
    val P1 = Pair(0.452, 0.07)
    val P2 = Pair(0.8, 0.15)
    val P3 = Pair(1.0, 0.4)
    const val MIN_POWER = 0.08
}

object Strafe {
    val P1 = Pair(0.43, 0.05)
    val P2 = Pair(0.6, 0.4)
    val P3 = Pair(0.9, 0.7)
    const val MIN_POWER = 0.15
}

object Heading {
    val P1 = Pair(0.47, 0.055)
    val P2 = Pair(0.624, 0.45)
    val P3 = Pair(1.0, 0.5)
    const val MIN_POWER = 0.1
}

const val DEAD_ZONE = 0.05

fun GamepadTriggers.sticksCentered() = sticksCentered(
    leftStickX.value, leftStickY.value,
    rightStickX.value, rightStickY.value
)

fun sticksCentered(leftX: Double, leftY: Double, rightX: Double, rightY: Double): Boolean =
    hypot(leftX, leftY) <= DEAD_ZONE && hypot(rightX, rightY) <= DEAD_ZONE

fun smoothForward(n: Double) = smooth(n, Forward.P1, Forward.P2, Forward.P3, Forward.MIN_POWER)

fun smoothStrafe(n: Double) = smooth(n, Strafe.P1, Strafe.P2, Strafe.P3, Strafe.MIN_POWER)

fun smoothHeading(n: Double) = smooth(n, Heading.P1, Heading.P2, Heading.P3, Heading.MIN_POWER)

fun smooth(
    n: Double,
    p1: Pair<Double, Double>,
    p2: Pair<Double, Double>,
    p3: Pair<Double, Double>,
    minPower: Double = Forward.MIN_POWER
): Double {
    val (x1, y1) = p1
    val (x2, y2) = p2
    val (x3, y3) = p3
    if(!n.isFinite() || abs(n) <= DEAD_ZONE) return 0.0
    if(!y1.isFinite() || !y2.isFinite() || !y3.isFinite() || !minPower.isFinite()) return 0.0
    if(!x1.isFinite() || !x2.isFinite() || !x3.isFinite()) return 0.0
    if(abs(n) >= 1.0) return sign(n)

    val input = (abs(n) - DEAD_ZONE) / (1.0 - DEAD_ZONE)
    val a = x1.coerceIn(0.0, 1.0)
    val b = x2.coerceIn(a, 1.0)
    val c = x3.coerceIn(b, 1.0)
    val t = xParam(input, a, b, c)
    val curve = bezier(t, y1.coerceIn(0.0, 1.0), y2.coerceIn(0.0, 1.0), y3.coerceIn(0.0, 1.0))
    val floor = minPower.coerceIn(0.0, 1.0)
    return sign(n) * (floor + (1.0 - floor) * curve)
}

private fun bezier(t: Double, a: Double, b: Double, c: Double): Double {
    val u = 1.0 - t
    return 4 * u * u * u * t * a + 6 * u * u * t * t * b + 4 * u * t * t * t * c + t * t * t * t
}

private fun xParam(input: Double, a: Double, b: Double, c: Double): Double {
    var low = 0.0
    var high = 1.0
    repeat(12) {
        val mid = (low + high) / 2
        if(bezier(mid, a, b, c) < input) low = mid else high = mid
    }
    return (low + high) / 2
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
