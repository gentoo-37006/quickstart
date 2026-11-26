package org.firstinspires.ftc.teamcode.util

import com.acmerobotics.dashboard.config.Config
import gentoo.myrelib.config.ComponentConfig
import org.firstinspires.ftc.teamcode.Robot

/**
 * The single dashboard-facing source of component enablement.
 * Once a robot instance is created, its component availability cannot be changed.
 */
@Config
object Config : ComponentConfig() {
    @JvmField
    var enable_dashboard_telemetry: Boolean = true

    @JvmField
    var disable_actions: Boolean = false

    @JvmField
    var disable_motion: Boolean = false

    override fun componentBindings() = bind(
        Robot::actions to disable_actions,
        Robot::motion to disable_motion,
    )
}