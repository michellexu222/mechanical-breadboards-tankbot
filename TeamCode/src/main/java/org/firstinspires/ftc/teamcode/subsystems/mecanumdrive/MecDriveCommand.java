package org.firstinspires.ftc.teamcode.subsystems.mecanumdrive;

import com.arcrobotics.ftclib.command.CommandBase;

import java.util.function.DoubleSupplier;


public class MecDriveCommand extends CommandBase {
    private final MecanumDriveSubsystem mecanumDriveSubsystem;
    private final DoubleSupplier strafe, forward, turn;

    public MecDriveCommand(MecanumDriveSubsystem mecDrive, DoubleSupplier strafe, DoubleSupplier forward, DoubleSupplier turn) {
        this.mecanumDriveSubsystem = mecDrive;
        this.strafe = strafe;
        this.forward = forward;
        this.turn = turn;
        addRequirements(mecanumDriveSubsystem);


    }
    @Override
    public void execute() {
        mecanumDriveSubsystem.driveRobotCentric(strafe.getAsDouble(), forward.getAsDouble(), turn.getAsDouble());
    }
}
