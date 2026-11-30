package org.firstinspires.ftc.teamcode.util

import com.acmerobotics.dashboard.config.Config
import gentoo.myrelib.component.ComponentConfig
import org.firstinspires.ftc.teamcode.Robot

@Config
object Config : ComponentConfig() {
    @JvmField
    var enable_dashboard_telemetry: Boolean = true

    @JvmField
    var disable_actions: Boolean = false

    @JvmField
    var disable_motion: Boolean = false

    @JvmField
    var disable_telemetry: Boolean = false

    override fun componentBindings() = bind(
        Robot::actions to disable_actions,
        Robot::motion to disable_motion,
        Robot::logger to disable_telemetry
    )
}