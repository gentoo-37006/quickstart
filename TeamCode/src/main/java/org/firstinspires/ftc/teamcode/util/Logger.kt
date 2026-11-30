package org.firstinspires.ftc.teamcode.util

import com.acmerobotics.dashboard.FtcDashboard
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry
import org.firstinspires.ftc.robotcore.external.Telemetry
import org.firstinspires.ftc.teamcode.Robot

object Logger {
    private const val UPDATE_INTERVAL_MS = 100
    private const val NANOS_PER_MS = 1_000_000L

    private enum class Diagnostic { POSITION, ACTIONS, LOOP_TIME }

    private class Batch {
        val values = linkedMapOf<String, () -> Any?>()
        val lines = mutableListOf<String>()
        val diagnostics = mutableSetOf<Diagnostic>()

        fun isEmpty() = values.isEmpty() && lines.isEmpty() && diagnostics.isEmpty()

        fun clear() {
            values.clear()
            lines.clear()
            diagnostics.clear()
        }
    }

    private class Session(val driverStation: Telemetry, val output: Telemetry) {
        val previousInterval = driverStation.msTransmissionInterval
        var pending = Batch()
        var completed = Batch()
        var lastTick = System.nanoTime()
        var lastUpdate = lastTick
        var publishing = false
    }

    private var session: Session? = null

    var loopDuration: Long = 0
        private set

    @JvmStatic
    fun init(telemetry: Telemetry) {
        detach()
        val dashboard =
            if(Config.enable_dashboard_telemetry) FtcDashboard.getInstance()?.telemetry else null
        val output = if(dashboard != null) MultipleTelemetry(telemetry, dashboard) else telemetry
        session = Session(telemetry, output)
        telemetry.msTransmissionInterval = UPDATE_INTERVAL_MS
        loopDuration = 0
    }

    internal fun detach() {
        val active = session ?: return
        session = null
        active.driverStation.msTransmissionInterval = active.previousInterval
    }

    @JvmStatic
    fun add(key: String, value: Any?) = add(key) { value }

    /** Keeps the latest supplier for this key and reads it just before publishing. */
    @JvmStatic
    @JvmName("addLazy")
    fun add(key: String, value: () -> Any?) {
        session?.pending?.values?.set(key, value)
    }

    @JvmStatic
    fun add(text: String) {
        session?.pending?.lines?.add(text)
    }

    @JvmStatic
    fun addPosition() = request(Diagnostic.POSITION)

    @JvmStatic
    fun addActions() = request(Diagnostic.ACTIONS)

    @JvmStatic
    fun addLoopTime() = request(Diagnostic.LOOP_TIME)

    private fun request(diagnostic: Diagnostic) {
        session?.pending?.diagnostics?.add(diagnostic)
    }

    /** Closes the current tick, keeping the newest nonempty batch for publication. */
    @JvmStatic
    fun tick() {
        val active = session ?: return
        if(active.publishing) return
        val now = System.nanoTime()
        loopDuration = (now - active.lastTick) / NANOS_PER_MS
        active.lastTick = now

        val pending = active.pending
        if(!pending.isEmpty()) {
            active.pending = active.completed
            active.pending.clear()
            active.completed = pending
        }
        publish(active)
    }

    @JvmStatic
    fun shouldUpdate() = session?.let(::isDue) ?: false

    @JvmStatic
    fun update() {
        session?.let(::publish)
    }

    private fun isDue(active: Session) =
        System.nanoTime() - active.lastUpdate >= UPDATE_INTERVAL_MS * NANOS_PER_MS

    private fun publish(active: Session) {
        val batch = active.completed
        if(active.publishing || batch.isEmpty() || !isDue(active)) return

        active.publishing = true
        try {
            if(Diagnostic.POSITION in batch.diagnostics) batch.samplePosition()
            if(Diagnostic.ACTIONS in batch.diagnostics) batch.sampleActions()
            if(Diagnostic.LOOP_TIME in batch.diagnostics) batch.values.putIfAbsent("Loop Time") { "$loopDuration ms" }
            for((key, read) in batch.values) {
                active.output.addData(key, read())
            }
            for(line in batch.lines) {
                active.output.addLine(line)
            }
            active.output.update()
        }
        finally {
            batch.clear()
            active.lastUpdate = System.nanoTime()
            active.publishing = false
        }
    }

    private fun Batch.samplePosition() {
        if(!Robot.isInited) return
        val pose = Robot.strictPose ?: return
        values.putIfAbsent("X Pos") { pose.x.round(2) }
        values.putIfAbsent("Y Pos") { pose.y.round(2) }
        values.putIfAbsent("Heading") { "${pose.theta.round(2)}°" }
    }

    private fun Batch.sampleActions() {
        if(!Robot.isInited) {
            values.putIfAbsent("Actions") { "robot not initialized" }
            return
        }
        val running = Robot.runningActions
        values.putIfAbsent("Active States") { running.keys.toString() }
        lines.add("Running Actions:")
        for(action in running.values) {
            lines.addAll(action.getDebugLines())
        }
    }
}
