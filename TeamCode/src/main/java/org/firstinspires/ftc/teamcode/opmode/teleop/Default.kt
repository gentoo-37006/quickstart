package org.firstinspires.ftc.teamcode.opmode.teleop

import gentoo.myrelib.util.Alliance
import org.firstinspires.ftc.teamcode.util.Poses

open class Default(alliance: Alliance) : MainTeleop(alliance) {
    override val startPose = Alliance.RED to Poses.START_RED_DEFAULT
}