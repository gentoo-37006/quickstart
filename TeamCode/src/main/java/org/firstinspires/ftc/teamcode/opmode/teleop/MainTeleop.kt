package org.firstinspires.ftc.teamcode.opmode.teleop

import gentoo.myrelib.input.GamepadTriggers
import gentoo.myrelib.opmode.Teleop
import gentoo.myrelib.util.Alliance
import org.firstinspires.ftc.teamcode.action.Actions

abstract class MainTeleop(alliance: Alliance) : Teleop(alliance) {
    override fun playStart() {
        Actions.EXAMPLE.submit()
    }

    override fun driverBindings(gamepad: GamepadTriggers) {
    }

    override fun operatorBindings(gamepad: GamepadTriggers) {
    }
}