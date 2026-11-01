package org.firstinspires.ftc.teamcode.opmodes;

import com.arcrobotics.ftclib.command.Command;
import com.arcrobotics.ftclib.gamepad.GamepadEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.subsystems.mecanumdrive.AlignToTagMecCommand;
import org.firstinspires.ftc.teamcode.subsystems.mecanumdrive.MecDriveCommand;
import org.firstinspires.ftc.teamcode.subsystems.mecanumdrive.MecanumDriveSubsystem;

public class MecanumRobotContainer extends BaseRobotContainer{
    private final MecanumDriveSubsystem drive;

    public MecanumRobotContainer(HardwareMap hardwareMap, GamepadEx driverGamepad, Telemetry telemetry) {
        super(hardwareMap, driverGamepad, telemetry);

        this.drive = new MecanumDriveSubsystem(hardwareMap);

        configureSharedBindings();

        drive.setDefaultCommand(new MecDriveCommand(
                drive,
                () -> -driverGamepad.getLeftY(),
                () -> driverGamepad.getLeftX(),
                () -> driverGamepad.getRightX()
        ));

        // drive-specific button bindings below (if needed)
        // driverGamepad.getGamepadButton(GamepadKeys.BUtton.Y).whenPressed(new ResetGyroCommand(drive));
    }

    @Override
    protected Command getAlignToTagCommand(int targetId) {
        return new AlignToTagMecCommand(drive, vision, targetId);
    }
}
