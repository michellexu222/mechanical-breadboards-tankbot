package org.firstinspires.ftc.teamcode;

import com.arcrobotics.ftclib.command.SubsystemBase;
import com.qualcomm.robotcore.hardware.DcMotor;

public class DriveTrainSubsystem {
    // declare variables:
    private final DcMotor intakeMotor;

    // constructor (parameter: hardwaredmap):
        // in constructor, create the motor instances
    DriveTrainSubsystem(DcMotor intakeMotor) {

        this.intakeMotor = intakeMotor;
    }

}
