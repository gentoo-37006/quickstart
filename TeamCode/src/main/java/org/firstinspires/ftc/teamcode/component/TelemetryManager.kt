package org.firstinspires.ftc.teamcode.component

import gentoo.myrelib.component.Component
import gentoo.myrelib.robot.State
import org.firstinspires.ftc.teamcode.Robot
import org.firstinspires.ftc.teamcode.util.Telemetry

/** The battery voltage is read at most this often: every read is a hub command. */
private const val VOLTAGE_READ_NANOS: Long = 500_000_000L

class TelemetryManager : Component() {
    private var voltageReadAt: Long? = null
    private var playing = false

    init {
        Telemetry.batteryVoltage = null
        if(!disabled) Telemetry.init(Robot.session.opMode.telemetry)
    }

    override fun tick() {
        // The loops before PLAY do less work; the statistics are for the match itself.
        if(!playing && Robot.state == State.PLAY) {
            playing = true
            Telemetry.resetLoopStats()
        }
        readVoltage()
        Telemetry.tick()
    }

    /** A dip shorter than the read interval can be missed: this is a guide, not a measurement. */
    private fun readVoltage() {
        val at = System.nanoTime()
        val last = voltageReadAt
        if(last != null && at - last < VOLTAGE_READ_NANOS) return
        voltageReadAt = at
        // The sensor itself, not its fallback of 12 V, so an unread battery shows no line.
        val read = runCatching { Robot.voltageSensor.sensor?.voltage }.getOrNull()
        if(read != null && read.isFinite() && read > 0.0) Telemetry.batteryVoltage = read
    }

    override fun release() {
        if(!disabled) Telemetry.detach()
    }
}
