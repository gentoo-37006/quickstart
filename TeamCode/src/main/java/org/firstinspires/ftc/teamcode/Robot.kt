package org.firstinspires.ftc.teamcode

import gentoo.myrelib.recording.MatchRecorder
import gentoo.myrelib.robot.BaseRobot
import org.firstinspires.ftc.teamcode.component.TelemetryManager
import org.firstinspires.ftc.teamcode.component.VoltageSensor
import org.firstinspires.ftc.teamcode.pedro.Constants
import org.firstinspires.ftc.teamcode.util.Config
import org.firstinspires.ftc.teamcode.util.Telemetry

/** The static robot object, with accessors for instance components. */
object Robot : BaseRobot() {
    // add components here

    val voltageSensor by component(::VoltageSensor)
    val telemetry by component(::TelemetryManager)

    /** The configuration for this season's robot. */
    override val config = Config

    /** Used to construct the PedroPathing follower. */
    override val followerFactory = Constants::create

    override fun configureRecording(recorder: MatchRecorder) {
        recorder.addState("pose") { strictPose }
        recorder.addState("following") { following }
        recorder.addState("pathT") { pathT }
        recorder.addState("actions") { runningActions.keys.map { it.name } }
        recorder.addState("loop time") { Telemetry.loopDuration }
        recorder.addState("loop max") { Telemetry.loopStats.takeWorst() }
        recorder.addState("battery volts") { Telemetry.batteryVoltage }
        recorder.addState("drive speed") { motion.speed }
    }

    override val LENGTH: Double = 16.0
    override val WIDTH: Double = 16.0
}
