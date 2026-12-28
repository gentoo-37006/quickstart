package org.firstinspires.ftc.teamcode.pedro;

import com.pedropathing.localization.Localizer;
import com.pedropathing.localization.MotionState;
import com.pedropathing.math.Pose;
import com.pedropathing.math.Velocity;
import com.pedropathing.revhub.localizers.PinpointConfig;
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.UnnormalizedAngleUnit;
import org.firstinspires.ftc.teamcode.util.Telemetry;

import java.util.OptionalDouble;

/**
 * Maps continuous Pinpoint readings into Pedro field coordinates without writing a pose to the IMU.
 */
public final class PinpointLocalizer implements Localizer {
    interface Sensor {
        // True requests a software zero after calibration.
        boolean reset();

        MotionState read();
    }

    private final Sensor sensor;
    private MotionState state = MotionState.zero();
    private MotionState raw;
    private Pose origin = Pose.zero();
    private Pose target = Pose.zero();
    private double cosine = 1.0;
    private double sine = 0.0;
    private boolean pendingPose;

    public PinpointLocalizer(HardwareMap hardwareMap, PinpointConfig config) {
        this(new Pinpoint(hardwareMap.get(GoBildaPinpointDriver.class, config.name.get()), config));
    }

    PinpointLocalizer(Sensor sensor) {
        this.sensor = sensor;
        reset();
    }

    @Override
    public void reset() {
        if(sensor.reset()) {
            raw = null;
            setPose(Pose.zero());
        }
        update();
    }

    @Override
    public MotionState state() {
        return state;
    }

    @Override
    public void setPose(Pose pose) {
        target = pose;
        pendingPose = true;
        if(raw == null) {
            state = MotionState.ofVelocity(pose, Velocity.zero());
        }
        else {
            applyReading();
        }
    }

    @Override
    public void update() {
        raw = sensor.read();
        if(raw != null) applyReading();
    }

    private void applyReading() {
        Pose position = raw.pose();
        if(pendingPose) {
            // Anchor the reset to a valid sample, even if the IMU was calibrating at setPose().
            origin = position;
            double rotation = target.heading() - origin.heading();
            cosine = Math.cos(rotation);
            sine = Math.sin(rotation);
            pendingPose = false;
        }

        double dx = position.x() - origin.x();
        double dy = position.y() - origin.y();
        Pose pose = new Pose(
            target.x() + cosine * dx - sine * dy,
            target.y() + sine * dx + cosine * dy,
            target.heading() + (position.heading() - origin.heading())
        );
        Velocity v = raw.velocity();
        state = MotionState.ofVelocity(pose, new Velocity(
            cosine * v.vx - sine * v.vy,
            sine * v.vx + cosine * v.vy,
            v.omega
        ));
    }

    static final class Pinpoint implements Sensor {
        private final GoBildaPinpointDriver driver;
        private final PinpointConfig config;
        private final DistanceUnit unit;
        private boolean awaitingFirstSample = true;

        Pinpoint(GoBildaPinpointDriver driver, PinpointConfig config) {
            this.config = config;
            unit = config.globalDistanceUnit.get();
            this.driver = driver;
            driver.setOffsets(config.xPodOffset.get(), config.yPodOffset.get(), config.offsetUnits.get());
            OptionalDouble ticks = config.ticksPerUnit.get();
            if(ticks.isPresent()) {
                driver.setEncoderResolution(ticks.getAsDouble(), config.encoderResolutionUnit.get());
            }
            else {
                driver.setEncoderResolution(config.podType.get());
            }
            driver.setEncoderDirections(config.xPodDirection.get(), config.yPodDirection.get());
        }

        @Override
        public boolean reset() {
            boolean zero;
            switch(config.resetMode.get()) {
                case NONE:
                    return false;
                case RESET_AND_RECALIBRATE_IMU:
                    zero = true;
                    break;
                case RECALIBRATE_IMU:
                    zero = false;
                    break;
                default:
                    throw new IllegalArgumentException("Unsupported Pinpoint reset mode");
            }
            // A hardware zero can exceed the SDK's 120-radian jump limit after many turns.
            driver.recalibrateIMU();
            try {
                Thread.sleep(500);
                return zero;
            }
            catch(InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException("Pinpoint calibration interrupted", e);
            }
        }

        @Override
        public MotionState read() {
            driver.update();
            if(awaitingFirstSample && driver.getDeviceStatus() == GoBildaPinpointDriver.DeviceStatus.FAULT_BAD_READ) {
                // Pinpoint can outlive the SDK cache. Seed it once, then require a separate
                // checked sample before using any position, heading or velocity.
                try {
                    driver.setErrorDetectionType(GoBildaPinpointDriver.ErrorDetectionType.NONE);
                    driver.update();
                }
                finally {
                    driver.setErrorDetectionType(GoBildaPinpointDriver.ErrorDetectionType.LOCAL_TEST);
                }
                driver.update();
            }
            if(driver.getDeviceStatus() != GoBildaPinpointDriver.DeviceStatus.READY) {
                Telemetry.add("Pinpoint", driver.getDeviceStatus());
                return null;
            }

            double x = driver.getPosX(unit);
            double y = driver.getPosY(unit);
            double heading = driver.getHeading(UnnormalizedAngleUnit.RADIANS);
            double vx = driver.getVelX(unit);
            double vy = driver.getVelY(unit);
            double omega = driver.getHeadingVelocity(UnnormalizedAngleUnit.RADIANS);
            if(!Double.isFinite(x) || !Double.isFinite(y) || !Double.isFinite(heading)
                || !Double.isFinite(vx) || !Double.isFinite(vy) || !Double.isFinite(omega)) {
                return null;
            }
            awaitingFirstSample = false;
            return MotionState.ofVelocity(new Pose(x, y, heading), new Velocity(vx, vy, omega));
        }
    }
}
