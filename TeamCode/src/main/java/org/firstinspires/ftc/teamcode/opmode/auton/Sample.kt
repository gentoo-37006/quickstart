package org.firstinspires.ftc.teamcode.opmode.auton

import gentoo.myrelib.opmode.Auton
import gentoo.myrelib.util.Alliance

open class Sample(alliance: Alliance) : Auton(alliance, {
    autonSequence(Alliance.RED)
})