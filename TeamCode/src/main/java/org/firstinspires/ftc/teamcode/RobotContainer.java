package org.firstinspires.ftc.teamcode;

import com.arcrobotics.ftclib.command.button.GamepadButton;
import com.arcrobotics.ftclib.command.button.Trigger;
import com.arcrobotics.ftclib.gamepad.GamepadEx;
import com.arcrobotics.ftclib.gamepad.GamepadKeys;
import com.qualcomm.robotcore.hardware.HardwareMap;

// Import all custom subsystems and commands
import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.IntakeSubsystem;;
import org.firstinspires.ftc.teamcode.PollenShooterSubsystem;
import org.firstinspires.ftc.teamcode.VisionSubsystem;
import org.firstinspires.ftc.teamcode.MainTeleOp;
import org.firstinspires.ftc.teamcode.OuttakeCommand;
import org.firstinspires.ftc.teamcode.RunIntakeCommand;

public class RobotContainer {
    // Declare Subsystems
    private final IntakeSubsystem intake;
    private final PollenShooterSubsystem pollenShooter;
    private final VisionSubsystem visionSubsystem;
    // Declare Gamepads
    private final GamepadEx gamepadEx1;

    public RobotContainer(HardwareMap hardwareMap, GamepadEx driverGamepad, Telemetry telemetry) {
        // Assign gamepad reference passed from the Command OpMode
        this.gamepadEx1 = driverGamepad;
        intake = new IntakeSubsystem(hardwareMap, telemetry);
        pollenShooter = new PollenShooterSubsystem(hardwareMap);
        visionSubsystem = new VisionSubsystem(hardwareMap);
        intake.register();


        configureButtonBindings();
        configureDefaultCommands();
    }

    private void configureButtonBindings() {
        // This example maps Gamepad 1 'A' Button to run the intake and uses whenPressed()
        gamepadEx1.getGamepadButton(GamepadKeys.Button.A).toggleWhenPressed(new RunIntakeCommand(intake)); // we pass in the subsystem we just created to the command
        gamepadEx1.getGamepadButton(GamepadKeys.Button.Y).whileHeld(new OuttakeCommand(intake));
        gamepadEx1.getGamepadButton(GamepadKeys.Trigger.RIGHT_TRIGGER).whileHeld(new PollenShooterCommand(pollenShooter, visionSubsystem));
    }
    private void configureDefaultCommands() {

    }
}