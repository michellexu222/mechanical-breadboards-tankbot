package org.firstinspires.ftc.teamcode.subsystems.tankdrive;

import com.arcrobotics.ftclib.command.SubsystemBase;
import com.arcrobotics.ftclib.drivebase.DifferentialDrive;
import com.arcrobotics.ftclib.hardware.motors.Motor.Encoder;
import com.arcrobotics.ftclib.hardware.motors.MotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class TankDriveSubsystem extends SubsystemBase {

    private final DifferentialDrive drive;

    private final MotorEx leftMotor, rightMotor;

    private final double WHEEL_DIAMETER = 10.0; // change using actual value

    public TankDriveSubsystem(HardwareMap hardwareMap) {

        leftMotor = new MotorEx(hardwareMap, "left_wheel_motor");
        rightMotor = new MotorEx(hardwareMap, "right_wheel_motor");

        drive = new DifferentialDrive(leftMotor, rightMotor);
    }

    public void driveArcade(double fwd, double rot) {
        drive.arcadeDrive(fwd, rot);
    }

    public void stop() {
        drive.stop();
    }

//    public double getLeftEncoderVal() {
//        return left.getPosition();
//    }
//
//    public double getLeftEncoderDistance() {
//        return left.getRevolutions() * WHEEL_DIAMETER * Math.PI;
//    }
//
//    public double getRightEncoderVal() {
//        return right.getPosition();
//    }
//
//    public double getRightEncoderDistance() {
//        return right.getRevolutions() * WHEEL_DIAMETER * Math.PI;
//    }
//
//    public void resetEncoders() {
//        left.reset();
//        right.reset();
//    }

//    public double getAverageEncoderDistance() {
//        return (getLeftEncoderDistance() + getRightEncoderDistance()) / 2.0;
//    }
}
