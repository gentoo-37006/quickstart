package org.firstinspires.ftc.teamcode.component

import gentoo.myrelib.component.Component

class VoltageSensor : Component() {
    val sensor = hardware.hardwareMap?.voltageSensor?.firstOrNull()

    val voltage get() = sensor?.voltage ?: 12.0

    override fun tick() {
    }

    companion object {
        @JvmField
        @Volatile
        var FULL_CHARGE = 13.4
    }
}