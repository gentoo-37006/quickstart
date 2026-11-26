package org.firstinspires.ftc.teamcode.util

import com.acmerobotics.dashboard.FtcDashboard
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry
import org.firstinspires.ftc.robotcore.external.Telemetry
import org.firstinspires.ftc.teamcode.Robot

object Logger {
    var loopDuration: Long = 0
        private set
    private var lastLoopTime: Long = 0
    private var telemetry: Telemetry? = null
    private var lastTelemetryTime: Long = 0

    @JvmStatic
    fun init(telemetry: Telemetry) {
        this.telemetry = if(Config.enable_dashboard_telemetry) MultipleTelemetry(
            telemetry,
            FtcDashboard.getInstance().telemetry
        )
        else telemetry

        val now = System.currentTimeMillis()
        lastLoopTime = now
        lastTelemetryTime = now
    }

    @JvmStatic
    fun add(key: String, value: Any?) {
        telemetry?.addData(key, value)
    }

    @JvmStatic
    fun add(text: String) {
        telemetry?.addLine(text)
    }

    @JvmStatic
    fun addPosition() {
        val pose = Robot.strictPose ?: return
        add("X Pos", pose.x.round(2))
        add("Y Pos", pose.y.round(2))
        add("Heading", "${pose.theta.round(2)}°")
    }

    @JvmStatic
    fun addActions() {
        if(!Robot.isInited) {
            add("Actions", "robot not initialized")
            return
        }
        add("Active States", Robot.runningActions.keys.toString())
        add("Running Actions:")
        for(action in Robot.runningActions.values) {
            val debugData = action.getDebugLines()
            for(line in debugData) {
                add(line)
            }
        }
    }

    @JvmStatic
    fun addLoopTime() {
        add("Loop Time", "$loopDuration ms")
    }

    @JvmStatic
    fun tick() {
        val now = System.currentTimeMillis()
        loopDuration = now - lastLoopTime
        lastLoopTime = now
    }

    @JvmStatic
    fun shouldUpdate(): Boolean {
        return System.currentTimeMillis() - lastTelemetryTime >= 100
    }

    @JvmStatic
    fun update() {
        telemetry?.update()
        lastTelemetryTime = System.currentTimeMillis()
    }
}