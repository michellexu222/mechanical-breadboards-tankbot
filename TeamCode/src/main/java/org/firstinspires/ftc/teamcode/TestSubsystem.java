package org.firstinspires.ftc.teamcode;

import com.arcrobotics.ftclib.command.SubsystemBase;
import com.qualcomm.robotcore.hardware.DcMotor;
import org.firstinspires.ftc.robotcore.external.Telemetry;

public class TestSubsystem extends SubsystemBase {
    private DcMotor testMotor;
    private Telemetry telemetry;

    public TestSubsystem(DcMotor motor, Telemetry telemetry) {
        this.testMotor = motor;
        this.telemetry = telemetry;
    }

    @Override
    public void periodic() {

    }
}

