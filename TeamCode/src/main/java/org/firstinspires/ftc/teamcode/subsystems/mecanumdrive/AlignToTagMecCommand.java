package org.firstinspires.ftc.teamcode.subsystems.mecanumdrive;

import com.arcrobotics.ftclib.command.CommandBase;
import com.arcrobotics.ftclib.controller.PIDController;

import org.firstinspires.ftc.teamcode.subsystems.vision.VisionSubsystem;

public class AlignToTagMecCommand extends CommandBase {
    private final MecanumDriveSubsystem drive;
    private final VisionSubsystem vision;
    private final int targetId;

    private final PIDController turnPID;

    public AlignToTagMecCommand(MecanumDriveSubsystem drive, VisionSubsystem vision, int targetId) {
        this.drive = drive;
        this.vision = vision;
        this.targetId = targetId;

        this.turnPID = new PIDController(0.03, 0.0, 0.002);
        this.turnPID.setTolerance(1.0); // 1 degree error tolerance

        addRequirements(drive);
    }

    @Override
    public void execute() {
        if (vision.hasTarget(targetId)) {
            double turnPower = turnPID.calculate(vision.getTX(targetId), 0);

            drive.driveRobotCentric(0.0, 0.0, turnPower);
        } else {
            drive.stop();
        }
    }

    @Override
    public boolean isFinished() {
        return vision.hasTarget(targetId) && turnPID.atSetPoint();
    }

    @Override
    public void end(boolean interrupted) {
        drive.stop();
    }
}
