package org.firstinspires.ftc.teamcode.util

import gentoo.myrelib.math.Pose.Companion.EAST_WALL
import gentoo.myrelib.math.Pose.Companion.NORTH_WALL
import gentoo.myrelib.math.Pose.Companion.SOUTH_WALL
import gentoo.myrelib.math.Pose.Companion.WEST_WALL
import gentoo.myrelib.math.Pose.Companion.startPose
import gentoo.myrelib.math.Pose.Heading
import gentoo.myrelib.math.Pose.Horizontal
import gentoo.myrelib.math.Pose.Offset

object Poses {
    val START_RED_DEFAULT = startPose(
        WEST_WALL,
        NORTH_WALL,
        Heading.SOUTH,
    )
    val START_RED_CLOSE = startPose(
        Horizontal(-24.0, Offset.POS),
        SOUTH_WALL,
        Heading.SOUTH,
    )
    val START_BLUE_DEFAULT = startPose(
        EAST_WALL,
        SOUTH_WALL,
        Heading.NORTH,
    )
    val START_BLUE_CLOSE = startPose(
        Horizontal(24.0, Offset.NEG),
        NORTH_WALL,
        Heading.NORTH,
    )
}