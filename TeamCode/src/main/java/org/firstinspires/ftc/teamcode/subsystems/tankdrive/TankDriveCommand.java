package org.firstinspires.ftc.teamcode.subsystems.tankdrive;

import com.arcrobotics.ftclib.command.CommandBase;

import java.util.function.DoubleSupplier;

public class TankDriveCommand extends CommandBase {

    private final TankDriveSubsystem drive;
    private final DoubleSupplier forward;
    private final DoubleSupplier rotation;

    public TankDriveCommand(TankDriveSubsystem subsystem, DoubleSupplier forward, DoubleSupplier rotation) {
        drive = subsystem;
        this.forward = forward;
        this.rotation = rotation;
        addRequirements(drive);
    }

    @Override
    public void execute() {
        drive.driveArcade(forward.getAsDouble(), rotation.getAsDouble());
    }

}
