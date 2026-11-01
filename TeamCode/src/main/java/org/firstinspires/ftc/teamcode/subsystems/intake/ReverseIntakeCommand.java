package org.firstinspires.ftc.teamcode.subsystems.intake;

import com.arcrobotics.ftclib.command.CommandBase;

public class ReverseIntakeCommand extends CommandBase {

    private final IntakeSubsystem intakeSubsystem;

    public ReverseIntakeCommand(IntakeSubsystem subsystem) {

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
