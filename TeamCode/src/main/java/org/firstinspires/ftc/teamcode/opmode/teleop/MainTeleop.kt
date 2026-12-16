package org.firstinspires.ftc.teamcode.opmode.teleop

import gentoo.myrelib.input.GamepadTriggers
import gentoo.myrelib.opmode.Teleop
import gentoo.myrelib.util.Alliance
import org.firstinspires.ftc.teamcode.Robot
import org.firstinspires.ftc.teamcode.action.Actions
import org.firstinspires.ftc.teamcode.action.DriverControl
import org.firstinspires.ftc.teamcode.util.Logger
import org.firstinspires.ftc.teamcode.util.round

abstract class MainTeleop(alliance: Alliance) : Teleop(alliance) {
    private var fieldCentric = true

    override fun playStart() {
        Actions.DRIVER_CONTROL(
            DriverControl.Input(inputs.driver) { fieldCentric }
        ).submit()
    }

    override fun driverBindings(gamepad: GamepadTriggers) {
    }

    override fun operatorBindings(gamepad: GamepadTriggers) {
        gamepad.y.then(gamepad.a).onTrue { setFieldCentric(gamepad, true) }
        gamepad.y.then(gamepad.b).onTrue { setFieldCentric(gamepad, false) }
    }

    private fun setFieldCentric(gamepad: GamepadTriggers, enabled: Boolean) {
        fieldCentric = enabled
        gamepad.rumble(1.0, 1.0, 500)
    }

    override fun playTick() {
        Logger.addPosition()
        Logger.addActions()
        Logger.addLoopTime()
    }
}
