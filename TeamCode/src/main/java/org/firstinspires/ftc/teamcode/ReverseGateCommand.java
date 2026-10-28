package org.firstinspires.ftc.teamcode;

import com.arcrobotics.ftclib.command.CommandBase;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;
import com.qualcomm.robotcore.hardware.CRServo;

public class ReverseGateCommand extends Command Base {
    private CRServo feederServo;

    public ReverseGateCommand (HardwareMap hardwareMap PollenShooterSubsystem subsytem) {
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