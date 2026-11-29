package org.firstinspires.ftc.teamcode.opmodes;

import com.arcrobotics.ftclib.command.InstantCommand;
import com.arcrobotics.ftclib.command.button.Button;
import com.arcrobotics.ftclib.command.button.Trigger;
import com.arcrobotics.ftclib.gamepad.GamepadEx;
import com.arcrobotics.ftclib.gamepad.GamepadKeys;
import com.qualcomm.robotcore.hardware.HardwareMap;

// Import all custom subsystems and commands
import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.subsystems.intake.IntakeSubsystem;
import org.firstinspires.ftc.teamcode.subsystems.intake.ReverseIntakeCommand;
import org.firstinspires.ftc.teamcode.subsystems.pollenshooter.PollenShooterCommand;
import org.firstinspires.ftc.teamcode.subsystems.pollenshooter.PollenShooterSubsystem;
import org.firstinspires.ftc.teamcode.subsystems.tankdrive.TankDriveCommand;
import org.firstinspires.ftc.teamcode.subsystems.tankdrive.TankDriveSubsystem;
import org.firstinspires.ftc.teamcode.subsystems.vision.VisionSubsystem;
import org.firstinspires.ftc.teamcode.subsystems.transfer.TransferSubsystem;
import org.firstinspires.ftc.teamcode.subsystems.transfer.OpenGateCommand;

public class TankRobotContainer {
    private final TankDriveSubsystem drive;
    protected final IntakeSubsystem intake;
    protected final PollenShooterSubsystem pollenShooter;
    protected final VisionSubsystem vision;
    protected final TransferSubsystem transfer;

    // Declare Gamepads
    protected final GamepadEx gamepadEx1;

    private Button intakeButton;
    private Button reverseIntakeButton;
    private Trigger pollenTrigger;
    private Trigger transferTrigger;
    private Trigger gateTrigger;

    public TankRobotContainer(HardwareMap hardwareMap, GamepadEx driverGamepad, Telemetry telemetry) {

        this.drive = new TankDriveSubsystem(hardwareMap);
        this.gamepadEx1 = driverGamepad;
        intake = new IntakeSubsystem(hardwareMap, telemetry);
        pollenShooter = new PollenShooterSubsystem(hardwareMap);
        vision = new VisionSubsystem(hardwareMap, telemetry);
        transfer = new TransferSubsystem(hardwareMap);

        configureButtonBindings();
        configureDefaultBindings();


        // drive-specific button bindings below (if needed)
        // driverGamepad.getGamepadButton(GamepadKeys.Button.Y).whenPressed(new ResetGyroCommand(drive));
    }

    private void configureButtonBindings() {
        // This example maps Gamepad 1 'A' Button to run the intake and uses whenPressed()
        //gamepadEx1.getGamepadButton(GamepadKeys.Button.A).toggleWhenPressed(new RunIntakeCommand(intake)); // we pass in the subsystem we just created to the command
        //gamepadEx1.getGamepadButton(GamepadKeys.Button.Y).whileHeld(new ReverseIntakeCommand(intake));
// 1. Intake toggles ON/OFF when A is pressed
        intakeButton = gamepadEx1.getGamepadButton(GamepadKeys.Button.A);
        intakeButton.whenPressed(new InstantCommand(() -> intake.toggleIntake(), intake));

// 2. Reverse Intake runs while Y is held
        reverseIntakeButton = gamepadEx1.getGamepadButton(GamepadKeys.Button.Y);
        reverseIntakeButton.whileHeld(new ReverseIntakeCommand(intake));

// 3. Shooter toggles ON/OFF with Left Trigger
        pollenTrigger = new Trigger(() -> gamepadEx1.getTrigger(GamepadKeys.Trigger.LEFT_TRIGGER) > 0.5);
        pollenTrigger.toggleWhenActive(new PollenShooterCommand(pollenShooter, vision, 30));

// 4. Gate opens while Right Trigger is held
        gateTrigger = new Trigger(() -> gamepadEx1.getTrigger(GamepadKeys.Trigger.RIGHT_TRIGGER) > 0.5);
        gateTrigger.whileActiveContinuous(new OpenGateCommand(transfer));

// 5. Transfer runs if EITHER the intake is currently ON OR the Right Trigger is held
        transferTrigger = new Trigger(() ->
                intake.isIntakeOn() || gamepadEx1.getTrigger(GamepadKeys.Trigger.RIGHT_TRIGGER) > 0.5
        );
        //transferTrigger.whileActiveContinuous(new RunTransferCommand(transfer));
    }

    private void configureDefaultBindings() {
        drive.setDefaultCommand(new TankDriveCommand(
                drive,
                () -> this.gamepadEx1.getLeftX(),
                () -> this.gamepadEx1.getRightY()
        ));
    }

}
