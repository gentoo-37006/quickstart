package org.firstinspires.ftc.teamcode.component

import gentoo.myrelib.component.Component
import gentoo.myrelib.hardware.HardwareAccess

class VoltageSensor(hardware: HardwareAccess, disabled: Boolean) : Component(hardware, disabled) {
    val sensor = this.hardware.hardwareMapOrNull?.voltageSensor?.firstOrNull()

    val voltage get() = sensor?.voltage ?: 12.0

    override fun tick() {
    }

    companion object {
        @JvmField
        @Volatile
        var FULL_CHARGE = 12.9
    }
}