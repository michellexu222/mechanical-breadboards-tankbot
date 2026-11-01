package org.firstinspires.ftc.teamcode.subsystems.transfer;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.CRServo;

import org.firstinspires.ftc.teamcode.subsystems.pollenshooter.PollenShooterSubsystem;

public class ReverseGateCommand extends Command Base {
    private CRServo feederServo;

    public ReverseGateCommand (HardwareMap hardwareMap PollenShooterSubsystem subsystem) {
        this.pollenShooterSubsystem = subsytem;
        addRequirements(pollenShooterSubsystem);

 }

@Override
    public void initialize() {
        pollenShooterSubsystem.ReverseGate();
    }

    @Override
    public void execute () {

    }

    @Override
    public boolean isFinished() {
        return false;
    }

    @Override
    public void end(boolean interrupted) {
        pollenShooterSubsystem.stopReverseGate();
    }
 

}