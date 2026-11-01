package org.firstinspires.ftc.teamcode.opmodes;

import com.arcrobotics.ftclib.gamepad.GamepadEx;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.arcrobotics.ftclib.command.CommandOpMode;

import org.firstinspires.ftc.teamcode.subsystems.intake.IntakeSubsystem;
import org.firstinspires.ftc.teamcode.subsystems.tankdrive.TankDriveSubsystem;


@TeleOp
public class MainTeleOpTank extends CommandOpMode{
    private IntakeSubsystem intakeSubsystem;
    private GamepadEx gamepadEx1;

    private TankRobotContainer robotContainer;

    @Override
    public void initialize() {
        gamepadEx1 = new GamepadEx(gamepad1); // wrap the gamepad in a GamepadEx object to use the button binding features of FTCLib
        robotContainer = new TankRobotContainer(hardwareMap, gamepadEx1, telemetry);

        telemetry.addData("Status", "Initialized");
    }
}
