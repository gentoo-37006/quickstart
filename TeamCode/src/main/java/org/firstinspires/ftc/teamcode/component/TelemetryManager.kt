package org.firstinspires.ftc.teamcode.component

import gentoo.myrelib.component.Component
import org.firstinspires.ftc.teamcode.Robot
import org.firstinspires.ftc.teamcode.util.Logger

class TelemetryManager : Component() {
    init {
        if(!disabled) Logger.init(Robot.session.opMode.telemetry)
    }

    override fun tick() {
        if(!disabled) Logger.tick()
    }

    override fun release() = Logger.detach()
}
