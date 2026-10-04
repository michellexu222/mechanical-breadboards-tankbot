package org.firstinspires.ftc.teamcode;

import com.arcrobotics.ftclib.command.CommandBase;

public class OuttakeCommand extends CommandBase {

    private final IntakeSubsystem intakeSubsystem;

    public OuttakeCommand(IntakeSubsystem subsystem) {

        this.intakeSubsystem = subsystem;
        addRequirements(intakeSubsystem);

    }

    @Override
    public void initialize() {
        intakeSubsystem.runOuttake();
    }

    @Override
    public void execute () {

    }

    @Override
    public boolean isFinished() {
        return false;
    }

    @Override
    public void end(boolean interrupted) {
        intakeSubsystem.stopIntake();
    }
}
