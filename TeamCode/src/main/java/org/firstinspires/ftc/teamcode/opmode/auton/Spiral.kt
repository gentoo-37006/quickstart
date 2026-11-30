package org.firstinspires.ftc.teamcode.opmode.auton

import gentoo.myrelib.math.Pose
import gentoo.myrelib.opmode.Auton
import gentoo.myrelib.pathing.Path
import gentoo.myrelib.pathing.Spline
import gentoo.myrelib.util.Alliance
import org.firstinspires.ftc.teamcode.action.Actions

open class Spiral(alliance: Alliance) : Auton(alliance, {
    val spiral = Path(
        Spline(
            Pose(0.0, 0.0),
            Pose(-6.5, -3.2),
            Pose(-11.3, 1.0),
            Pose(-12.6, 4.9),
        ),
        Spline(
            Pose(-12.6, 4.9),
            Pose(-14.0, 8.7),
            Pose(-12.4, 14.0),
            Pose(-9.2, 17.3),
        ),
        Spline(
            Pose(-9.2, 17.3),
            Pose(-6.0, 20.5),
            Pose(1.0, 22.1),
            Pose(5.6, 21.0),
        ),
        Spline(
            Pose(5.6, 21.0),
            Pose(10.3, 19.9),
            Pose(15.7, 17.6),
            Pose(18.3, 13.1),
        ),
        Spline(
            Pose(18.3, 13.1),
            Pose(20.8, 8.5),
            Pose(21.9, 1.3),
            Pose(21.4, -4.0),
        ),
        Spline(
            Pose(21.4, -4.0),
            Pose(20.8, -9.3),
            Pose(15.4, -16.3),
            Pose(10.4, -19.0),
        ),
        Spline(
            Pose(10.4, -19.0),
            Pose(5.4, -21.8),
            Pose(-6.0, -23.0),
            Pose(-12.0, -21.2),
        ),
        Spline(
            Pose(-12.0, -21.2),
            Pose(-17.9, -19.3),
            Pose(-25.1, -13.2),
            Pose(-28.2, -8.9),
        ),
        Spline(
            Pose(-28.2, -8.9),
            Pose(-31.3, -4.5),
            Pose(-33.6, 4.2),
            Pose(-33.8, 11.2),
        ),
        Spline(
            Pose(-33.8, 11.2),
            Pose(-34.0, 18.2),
            Pose(-30.1, 27.6),
            Pose(-25.7, 31.9),
        ),
        Spline(
            Pose(-25.7, 31.9),
            Pose(-21.3, 36.2),
            Pose(-13.1, 40.9),
            Pose(-4.8, 42.5),
        ),
        Spline(
            Pose(-4.8, 42.5),
            Pose(3.5, 44.2),
            Pose(13.8, 42.2),
            Pose(18.4, 40.3),
        ),
        Spline(
            Pose(18.4, 40.3),
            Pose(22.9, 38.4),
            Pose(31.3, 32.6),
            Pose(35.1, 27.1),
        ),
        Spline(
            Pose(35.1, 27.1),
            Pose(38.9, 21.7),
            Pose(41.3, 12.7),
            Pose(42.1, 8.3),
        ),
        Spline(
            Pose(42.1, 8.3),
            Pose(42.9, 3.9),
            Pose(42.7, -8.6),
            Pose(41.2, -14.0),
        ),
        Spline(
            Pose(41.2, -14.0),
            Pose(39.6, -19.3),
            Pose(35.4, -28.5),
            Pose(30.0, -33.0),
        ),
        Spline(
            Pose(30.0, -33.0),
            Pose(24.6, -37.5),
            Pose(15.6, -44.2),
            Pose(0.2, -45.7),
        ),
    ).tangentHeading()

    autonSequence(Alliance.RED)
        .path(
            spiral
                .submitAt(0.5, Actions.EXAMPLE)
                .removeAt(0.7, Actions.EXAMPLE)
        )
})