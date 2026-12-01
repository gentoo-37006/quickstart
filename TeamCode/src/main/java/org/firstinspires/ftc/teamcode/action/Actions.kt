package org.firstinspires.ftc.teamcode.action

import gentoo.myrelib.action.Instant
import gentoo.myrelib.action.actionType

object Actions {
    val DRIVER_CONTROL by actionType { input: DriverControl.Input ->
        DriverControl(input)
    }

    val EXAMPLE by actionType {
        Instant {}
    }
}
