package org.firstinspires.ftc.teamcode.subsystems.transfer;

import com.arcrobotics.ftclib.command.CommandBase;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.CRServo;

import org.firstinspires.ftc.teamcode.subsystems.pollenshooter.PollenShooterSubsystem;

public class ReverseGateCommand extends CommandBase {
    private CRServo feederServo;

    public ReverseGateCommand (HardwareMap hardwareMap) {
//        this.pollenShooterSubsystem = subsystem;
//        addRequirements(pollenShooterSubsystem);

 }

//@Override
//    public void initialize() {
//        pollenShooterSubsystem.ReverseGate();
//    }
//
//    @Override
//    public void execute () {
//
//    }

    @Override
    public boolean isFinished() {
        return false;
    }
//
//    @Override
//    public void end(boolean interrupted) {
//        pollenShooterSubsystem.stopReverseGate();
//    }
 

}
