package org.firstinspires.ftc.teamcode.subsystems.pollenshooter;

import com.arcrobotics.ftclib.command.SubsystemBase;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

import java.util.Map;
import java.util.TreeMap;

public class PollenShooterSubsystem extends SubsystemBase {
    private final TreeMap<Double, Double> velocityTable = new TreeMap<>();
    private final DcMotorEx flywheel;

    // private final PIDFCoefficients coeffs = new PIDFCoefficients(1,1,1,1);
    public PollenShooterSubsystem (HardwareMap hardwareMap) {
        flywheel = hardwareMap.get(DcMotorEx.class, "shooter_motor");
        flywheel.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
        // flywheel.setPIDFCoefficients(coeffs);
        // populate velocity table later
        velocityTable.put(0.65,2000.0); // (ty (degrees - use limelight readings), velocity (ticks per second))
        velocityTable.put(2.0, 2000.0);
    }

    public void runFlywheel (double ty) {
        double targetVel = getTargetVelocity(ty);
        flywheel.setVelocity(targetVel);

    }

    public void stopFlywheel() {
        flywheel.setPower(0);
    }

    private double getTargetVelocity(double ty) {
        assert !(velocityTable.isEmpty());

        Map.Entry<Double, Double> low = velocityTable.floorEntry(ty);
        Map.Entry<Double, Double> high = velocityTable.ceilingEntry(ty);

        // if distance out of bounds of table
        if (low == null) return high.getValue();
        if (high == null) return low.getValue();

        if (low.getKey().equals(high.getKey())) return low.getValue(); // if exact match

        double x0 = low.getKey(), y0 = low.getValue();
        double x1 = high.getKey(), y1 = high.getValue();

        return y0 + (ty - x0) * ((y1 - y0) / (x1 - x0));
    }
}