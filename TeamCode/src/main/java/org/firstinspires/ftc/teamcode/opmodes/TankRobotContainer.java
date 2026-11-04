package org.firstinspires.ftc.teamcode.opmodes;

import com.arcrobotics.ftclib.command.Command;
import com.arcrobotics.ftclib.gamepad.GamepadEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.subsystems.mecanumdrive.AlignToTagMecCommand;
import org.firstinspires.ftc.teamcode.subsystems.tankdrive.AlignToTagTankCommand;
import org.firstinspires.ftc.teamcode.subsystems.tankdrive.TankDriveCommand;
import org.firstinspires.ftc.teamcode.subsystems.tankdrive.TankDriveSubsystem;

public class TankRobotContainer extends BaseRobotContainer {
    private final TankDriveSubsystem drive;

    public TankRobotContainer(HardwareMap hardwareMap, GamepadEx driverGamepad, Telemetry telemetry) {
        super(hardwareMap, driverGamepad, telemetry);

        this.drive = new TankDriveSubsystem(hardwareMap);

        drive.setDefaultCommand(new TankDriveCommand(
                drive,
                () -> -driverGamepad.getLeftY(), // forward / backward
                () -> driverGamepad.getRightX() // rotation
        ));

        configureSharedBindings();
    }
    @Override
    protected Command getAlignToTagCommand(int targetId) {
        return new AlignToTagTankCommand(drive, vision, targetId);
    }
}
