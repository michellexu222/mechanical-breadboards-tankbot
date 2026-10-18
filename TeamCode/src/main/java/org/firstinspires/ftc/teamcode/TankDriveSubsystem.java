package org.firstinspires.ftc.teamcode;

import com.arcrobotics.ftclib.command.SubsystemBase;
import com.arcrobotics.ftclib.drivebase.DifferentialDrive;
import com.arcrobotics.ftclib.hardware.motors.Motor.Encoder;
import com.arcrobotics.ftclib.hardware.motors.MotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class TankDriveSubsystem extends SubsystemBase {

    private final DifferentialDrive drive;

    private final Encoder left, right;

    private final double WHEEL_DIAMETER;

    public TankDriveSubsystem(MotorEx leftMotor, MotorEx rightMotor, final double diameter) {
        left = leftMotor.encoder;
        right = rightMotor.encoder;

        WHEEL_DIAMETER = diameter;

        drive = new DifferentialDrive(leftMotor, rightMotor);
    }

    public TankDriveSubsystem(HardwareMap hMap, final String leftMotorName, String rightMotorName,
                          final double diameter) {
        this(new MotorEx(hMap, leftMotorName), new MotorEx(hMap, rightMotorName), diameter);
    }

    public void drive(double fwd, double rot) {
        drive.arcadeDrive(fwd, rot);
    }

    public double getLeftEncoderVal() {
        return left.getPosition();
    }

    public double getLeftEncoderDistance() {
        return left.getRevolutions() * WHEEL_DIAMETER * Math.PI;
    }

    public double getRightEncoderVal() {
        return right.getPosition();
    }

    public double getRightEncoderDistance() {
        return right.getRevolutions() * WHEEL_DIAMETER * Math.PI;
    }

    public void resetEncoders() {
        left.reset();
        right.reset();
    }

    public double getAverageEncoderDistance() {
        return (getLeftEncoderDistance() + getRightEncoderDistance()) / 2.0;
    }
}
