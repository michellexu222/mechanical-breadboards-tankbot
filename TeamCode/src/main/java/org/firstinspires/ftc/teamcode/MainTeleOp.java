package org.firstinspires.ftc.teamcode;

import com.arcrobotics.ftclib.gamepad.GamepadEx;
import com.arcrobotics.ftclib.gamepad.GamepadKeys;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.arcrobotics.ftclib.command.CommandOpMode;

/*
Some background info:
- The Command Scheduler is essentially the "brain" / engine of FTCLib's command-based framework;
  it manages and coordinates the execution of all the commands and subsystems.
 */

@TeleOp // Denotes this as a TeleOp, @Autonomous would denote it as an autonomous op mode
public class MainTeleOp extends CommandOpMode{

    // Declare our subsystems here, as well as things like Gamepads
    // In this example, we have a demo intake subsystem with a command to run the intake
    private IntakeSubsystem intakeSubsystem;
    private GamepadEx gamepadEx1;

    // the initialize() method in a CommandOpMode is called when the 'init' button is pressed on the driver station
    // this does NOT call the initialize() method of the commands, as that is handled by the command schedular once the op mode starts
    // here, we just instantiate our subsystems and commands, and set up any button bindings
    @Override // @Override just means that we are overriding a method from the parent class (CommandOpMode) with our own implementation
    public void initialize() {
        gamepadEx1 = new GamepadEx(gamepad1); // wrap the gamepad in a GamepadEx object to use the button binding features of FTCLib

        intakeSubsystem = new IntakeSubsystem(hardwareMap, telemetry); // first, we instantiate the subsystem(s), passing in the hardware map
                                                                   // and telemetry so it can access the motors/servos and send telemetry data
                                                                   // this subsystem will be used by the command we create later

        register(intakeSubsystem); // usually, we register subsystems with the command scheduler if you want the
                                 // subsystem's periodic() method to be called automatically from the get go.
                                 // setting a default command will register the subsystem automatically

        // Below, we bind the command to a button on the gamepad.
        // For example, here, we bind it to button A and use toggleWhenPressed() so that pressing the button will start the command and pressing it again will stop it
        gamepadEx1.getGamepadButton(GamepadKeys.Button.A).toggleWhenPressed(new RunIntakeCommand(intakeSubsystem)); // we pass in the subsystem we just created to the command
        gamepadEx1.getGamepadButton(GamepadKeys.Button.Y).whileHeld(new OuttakeCommand(intakeSubsystem));


        // Alternatively, we can set the default command for the subsystem which will run when no other command is using the subsystem
        intakeSubsystem.setDefaultCommand(new RunIntakeCommand(intakeSubsystem)); // practically, in this case, we would not want to set running intake as the default
        // You can actually bind a command to a button and set it as the default, but they must be separate instances of the command
        // an example usage of that would be to pass different parameters to each instance, say if you wanted the intake to run always
        // but pressing button A causes it to run faster - this could be done with one command with different inputs


        telemetry.addData("Status", "Initialized");
    }

    // the run() method in a CommandOpMode is called repeatedly while the op mode is active, and is where the command scheduler is run
    // explicitly writing the run() method is actually optional; we only have to include it if we want to override something, such as adding extra telemetry updates or other code to run every loop
    // the scheduler essentially continuously checks if any buttons have been pressed, running the appropriate commands if so, and
    // running the default command for any subsystems that are not currently being used by another command. It also manages the lifecycle of commands,
    // calling their initialize(), execute(), and end() methods as appropriate.
    @Override
    public void run() {
        super.run();
        telemetry.update();
    }
}
