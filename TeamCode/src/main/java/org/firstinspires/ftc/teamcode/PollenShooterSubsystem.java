package org.firstinspires.ftc.teamcode;

import com.arcrobotics.ftclib.command.SubsystemBase;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;

import java.util.TreeMap;

public class PollenShooterSubsystem extends SubsystemBase {
    private final TreeMap<Double, Double> velocityTable = new TreeMap<>();
    private final DcMotorEx flywheel;

    // private final PIDFCoefficients coeffs = new PIDFCoefficients(1,1,1,1);
    public PollenShooterSubsystem (HardwareMap hardwareMap) {
        flywheel = hardwareMap.get(DcMotorEx.class, "flywheel");
        flywheel.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
        // flywheel.setPIDFCoefficients(coeffs);
        // populate velocity table later
        // velocityTable.put(1,1);
    }

    public void runFlywheel (double distance) {
        //double targetVel = getTargetVelocity(distance);
        //flywheel.setVelocity(targetVel);

    }

    public void stopFlywheel() {
        flywheel.setPower(0);
    }

//    private double getTargetVelocity(double distance) {
//        //
//    }
}