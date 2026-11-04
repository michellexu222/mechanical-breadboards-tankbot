package org.firstinspires.ftc.teamcode.opmodes;

import com.arcrobotics.ftclib.command.Command;
import com.arcrobotics.ftclib.command.InstantCommand;
import com.arcrobotics.ftclib.command.SequentialCommandGroup;
import com.arcrobotics.ftclib.command.button.Button;
import com.arcrobotics.ftclib.command.button.Trigger;
import com.arcrobotics.ftclib.gamepad.GamepadEx;
import com.arcrobotics.ftclib.gamepad.GamepadKeys;
import com.arcrobotics.ftclib.gamepad.TriggerReader;
import com.qualcomm.robotcore.hardware.HardwareMap;

// Import all custom subsystems and commands
import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.subsystems.intake.IntakeSubsystem;
import org.firstinspires.ftc.teamcode.subsystems.intake.ReverseIntakeCommand;
import org.firstinspires.ftc.teamcode.subsystems.intake.RunIntakeCommand;
import org.firstinspires.ftc.teamcode.subsystems.pollenshooter.PollenShooterCommand;
import org.firstinspires.ftc.teamcode.subsystems.pollenshooter.PollenShooterSubsystem;
import org.firstinspires.ftc.teamcode.subsystems.vision.VisionSubsystem;
import org.firstinspires.ftc.teamcode.subsystems.transfer.TransferSubsystem;
import org.firstinspires.ftc.teamcode.subsystems.transfer.OpenGateCommand;


public abstract class BaseRobotContainer {
    // Declare Subsystems
    protected final IntakeSubsystem intake;
    protected final PollenShooterSubsystem pollenShooter;
    protected final VisionSubsystem vision;
    protected final TransferSubsystem transfer;
    
    // Declare Gamepads
    protected final GamepadEx gamepadEx1;

    private Button intakeButton;
    private Button reverseIntakeButton;
    private Trigger pollenTrigger;

    public BaseRobotContainer(HardwareMap hardwareMap, GamepadEx driverGamepad, Telemetry telemetry) {
        // Assign gamepad reference passed from the Command OpMode
        this.gamepadEx1 = driverGamepad;
        intake = new IntakeSubsystem(hardwareMap, telemetry);
        pollenShooter = new PollenShooterSubsystem(hardwareMap);
        vision = new VisionSubsystem(hardwareMap);
        transfer = new TransferSubsystem(hardwareMap);

        //configureButtonBindings(); // bind shared controls CALL IN CHILD CONSTRUCTORS AFTER HARDWARE INIT
        //configureDefaultCommands();
    }

    protected abstract Command getAlignToTagCommand(int targetId);
    protected void configureSharedBindings() {
        // This example maps Gamepad 1 'A' Button to run the intake and uses whenPressed()
        //gamepadEx1.getGamepadButton(GamepadKeys.Button.A).toggleWhenPressed(new RunIntakeCommand(intake)); // we pass in the subsystem we just created to the command
        //gamepadEx1.getGamepadButton(GamepadKeys.Button.Y).whileHeld(new ReverseIntakeCommand(intake));

        intakeButton = gamepadEx1.getGamepadButton(GamepadKeys.Button.A);
        intakeButton.whenPressed(
            new SequentialCommandGroup(
                new InstantCommand(() -> intake.toggleIntake(), intake),
                new OpenGateCommand(transfer)
            )
        );
        //intakeButton.whileHeld(new RunIntakeCommand(intake));
        //intakeButton.whenPressed(new InstantCommand(() -> intake.toggleIntake(), intake));

        reverseIntakeButton = gamepadEx1.getGamepadButton(GamepadKeys.Button.Y);
        reverseIntakeButton.whileHeld(new ReverseIntakeCommand(intake));

        pollenTrigger = new Trigger(() -> gamepadEx1.getTrigger(GamepadKeys.Trigger.RIGHT_TRIGGER) > 0.5);
        pollenTrigger.whileActiveContinuous(new PollenShooterCommand(pollenShooter, vision, 30));
    }
        

//        new Trigger(() -> gamepadEx1.getTrigger(GamepadKeys.Trigger.RIGHT_TRIGGER) > 0.5)
//                .whenActive(new PollenShooterCommand(pollenShooter, vision, 30));
//
////         uncomment for aim and shoot command
////        Command aimAndShoot = new SequentialCommandGroup(
////                getAlignToTagCommand(30),
////                new PollenShooterCommand(pollenShooter, vision, 30)
////        );
////
////        new Trigger(() -> gamepadEx1.getTrigger(GamepadKeys.Trigger.RIGHT_TRIGGER) > 0.5)
////                .whenActive(aimAndShoot);


//    protected void configureDefaultCommands() {
//
//    }
}