package org.firstinspires.ftc.teamcode.util

import com.acmerobotics.dashboard.config.Config
import gentoo.myrelib.component.ComponentConfig
import org.firstinspires.ftc.teamcode.Robot

@Config
object Config : ComponentConfig() {
    @JvmField
    var enable_actions: Boolean = true

    @JvmField
    var enable_motion: Boolean = true

    @JvmField
    var enable_telemetry: Boolean = true

    @JvmField
    var enable_dashboard_telemetry: Boolean = true

    override fun componentBindings() = bind(
        Robot::actions to enable_actions,
        Robot::motion to enable_motion,
        Robot::telemetry to enable_telemetry
    )
}