package org.firstinspires.ftc.teamcode.subsystems.mecanumdrive;

import com.arcrobotics.ftclib.command.SubsystemBase;
import com.arcrobotics.ftclib.drivebase.MecanumDrive;
import com.arcrobotics.ftclib.hardware.motors.Motor;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class MecanumDriveSubsystem extends SubsystemBase {
    private final MecanumDrive drive;
    private final Motor frontLeft, frontRight, backLeft, backRight;

    public MecanumDriveSubsystem(HardwareMap hardwareMap){
        frontLeft=new Motor(hardwareMap, "frontLeft");
        frontRight=new Motor(hardwareMap, "frontRight");
        backLeft=new Motor(hardwareMap, "backLeft");
        backRight=new Motor(hardwareMap, "backRight");

        drive = new MecanumDrive(frontLeft, frontRight, backLeft, backRight);


    }
    public void driveRobotCentric(double strafe, double forward, double turn){
        drive.driveRobotCentric(strafe, forward, turn);
    }

    public void stop() {
        drive.stop();
    }
}
