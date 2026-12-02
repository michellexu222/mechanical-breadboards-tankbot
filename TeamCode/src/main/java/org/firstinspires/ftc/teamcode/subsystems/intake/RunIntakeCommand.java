package org.firstinspires.ftc.teamcode.subsystems.intake;

import com.arcrobotics.ftclib.command.CommandBase;

public class RunIntakeCommand extends CommandBase {

    // Declare the subsystem that this command will use.
    // Like in subsystems, we usually declare them as private final variables so they can only be set in the constructor and not accidentally changed later
    private final IntakeSubsystem intakeSubsystem;

    // Constructor
    public RunIntakeCommand(IntakeSubsystem subsystem) {
        this.intakeSubsystem = subsystem;
        addRequirements(intakeSubsystem); // addRequirements() is a method from CommandBase that tells the command scheduler that the IntakeSubsystem is required
                                          // by this command, preventing other commands from using the subsystem. It will interrupt previous commands using the subsystem.
                                          // This prevents conflicts when multiple commands try to control the same subsystem at the same time.
    }

    // the initialize(), execute(), isFinished(), and end() methods are part of the command lifecycle, and are called by the command scheduler at appropriate times.
    // the function signatures are defined in the CommandBase class, and we override them here to provide our own implementation for this command.
    // the initialize() method is called when the command first runs, and is where we can set up any initial state or start any actions that should happen when the command starts.
    @Override
    public void initialize() {
        // stuff in initialize() runs once
        intakeSubsystem.setIntakePower(-1.0); // set the intake motor to run at full power when the command is initialized
    }

    @Override
    public void execute() {
        // can add code here to run repeatedly while the command is active
        // in this particular case, we don't need to do anything here since we just want the intake to run at full power until the command is interrupted
    }

    @Override
    public boolean isFinished() {
        return false; // Because we bound this command to a button with toggleWhenPressed(), pressing the button a second time will interrupt the command,
                      // so we do not need extra logic for stopping. Therefore, we can simply always return false here to keep the command running until interrupted.
        // in other cases isFinished could be conditioned based on sensor input, time elapsed, or other factors to determine when the command should end.
    }

    // the end() method is called when isFinished() returns true or when the command is interrupted
    // in our case, it would be interrupted, because toggleWhenPressed() will interrupt the command when the button is pressed a second time
    // a command is also interrupted when a second, newer command is called that requires the same subsystem
    @Override
    public void end(boolean interrupted) {
        intakeSubsystem.stopIntake(); // stop the intake motor when the command ends or is interrupted
    }
}
