package org.firstinspires.ftc.teamcode.opmode.teleop

import gentoo.myrelib.input.GamepadTriggers
import gentoo.myrelib.input.Trigger
import gentoo.myrelib.opmode.Teleop
import gentoo.myrelib.util.Alliance
import org.firstinspires.ftc.teamcode.action.Actions
import org.firstinspires.ftc.teamcode.action.DriverControl
import org.firstinspires.ftc.teamcode.util.Telemetry

abstract class MainTeleop(alliance: Alliance) : Teleop(alliance) {
    private var fieldCentric = false

    override fun playStart() {
        Actions.DRIVER_CONTROL(
            DriverControl.Input(inputs.driver) { fieldCentric }
        ).submit()
    }

    override fun GamepadTriggers.driverBindings() {
        fun normal(trigger: Trigger) = y.negate().then(trigger)
        fun override(trigger: Trigger) = y.then(trigger)

        // add teleop controls here
    }

    override fun GamepadTriggers.operatorBindings() {
        y.then(a)
            .onTrue { setFieldCentric(true) }
        y.then(b)
            .onTrue { setFieldCentric(false) }
    }

    private fun GamepadTriggers.setFieldCentric(enabled: Boolean) {
        fieldCentric = enabled
        rumble(1.0, 1.0, 500)
    }

    override fun playTick() {
        Telemetry.addPosition()
        Telemetry.addActions()
        Telemetry.addLoopTime()
    }
}
