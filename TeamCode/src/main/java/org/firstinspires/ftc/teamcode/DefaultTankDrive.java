package org.firstinspires.ftc.teamcode;

import com.arcrobotics.ftclib.command.CommandBase;

import java.util.function.DoubleSupplier;

public class DefaultTankDrive extends CommandBase {

    private final TankDriveSubsystem drive;
    private final DoubleSupplier forward;
    private final DoubleSupplier rotation;

    public DefaultTankDrive(TankDriveSubsystem subsystem, DoubleSupplier forward, DoubleSupplier rotation) {
        drive = subsystem;
        this.forward = forward;
        this.rotation = rotation;
        addRequirements(drive);
    }

    @Override
    public void execute() {
        drive.drive(forward.getAsDouble(), rotation.getAsDouble());
    }

}
