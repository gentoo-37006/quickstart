package org.firstinspires.ftc.teamcode.component

import gentoo.myrelib.component.Component
import org.firstinspires.ftc.teamcode.Robot
import org.firstinspires.ftc.teamcode.util.Logger

class TelemetryManager : Component() {
    override fun onAttach() = Logger.init(Robot.session.opMode.telemetry)

    override fun tick() = Logger.tick()

    override fun onDetach() = Logger.detach()
}
