package org.firstinspires.ftc.teamcode.subsystems.transfer;

import com.arcrobotics.ftclib.command.SubsystemBase;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;


public class TransferSubsystem extends SubsystemBase {
    private CRServo feederServo;
    public TransferSubsystem(HardwareMap hardwareMap) {
        feederServo = hardwareMap.get(CRServo.class, "feeder_servo");
    }


    public void openGate() {
        feederServo.setPower(1.0);
    }

    public void reverseGate() {
        feederServo.setPower(-1.0);
    }

    public void stopGate () {
        feederServo.setPower(0);
    }
}
