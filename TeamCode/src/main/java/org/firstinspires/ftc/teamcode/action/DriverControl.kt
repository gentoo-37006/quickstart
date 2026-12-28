package org.firstinspires.ftc.teamcode.action

import gentoo.myrelib.action.Action
import gentoo.myrelib.action.BlockedBehavior
import gentoo.myrelib.action.InterruptedBehavior
import gentoo.myrelib.input.GamepadTriggers
import org.firstinspires.ftc.teamcode.Robot
import org.firstinspires.ftc.teamcode.util.smoothForward
import org.firstinspires.ftc.teamcode.util.smoothHeading
import org.firstinspires.ftc.teamcode.util.smoothStrafe
import org.firstinspires.ftc.teamcode.util.stickHeading

class DriverControl(private val input: Input) : Action() {
    class Input(val gamepad: GamepadTriggers, val fieldCentric: () -> Boolean)

    private val motion = Robot.motion
    override val requirements = setOf(motion)

    override val actionInterruptedBehavior = InterruptedBehavior.SUSPEND

    override val actionBlockedBehavior = BlockedBehavior.QUEUE

    override fun tick() {
        val driver = input.gamepad
        val slow = driver.leftTriggerAxis.value > GamepadTriggers.TRIGGER_PRESS_THRESHOLD
        val scale = if(slow) SLOW_SCALE else 1.0
        val forward = smoothForward(-driver.leftStickY.value * scale)
        val strafe = smoothStrafe(driver.leftStickX.value * scale)
        val turn = driver.rightStickX.value

        if(input.fieldCentric()) {
            val forwardHeading = Robot.alliance?.forwardHeading() ?: 0.0
            val heading = stickHeading(turn, driver.rightStickY.value, forwardHeading)
            motion.moveFieldCentric(forward, strafe, heading, forwardHeading)
        }
        else {
            motion.moveRobotCentric(forward, strafe, smoothHeading(turn * scale))
        }
    }

    override fun stop(interrupted: Boolean) = motion.stop()

    private companion object {
        const val SLOW_SCALE = 0.8
    }
}
