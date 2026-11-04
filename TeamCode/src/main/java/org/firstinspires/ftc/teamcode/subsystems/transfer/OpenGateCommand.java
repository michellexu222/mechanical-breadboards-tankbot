package org.firstinspires.ftc.teamcode.subsystems.transfer;

import com.arcrobotics.ftclib.command.CommandBase;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.CRServo;

import org.firstinspires.ftc.teamcode.subsystems.pollenshooter.PollenShooterSubsystem;


public class OpenGateCommand extends CommandBase {
    private CRServo feederServo;

    public OpenGateCommand (HardwareMap hardwareMap, PollenShooterSubsystem subsystem) {
//        this.pollenShooterSubsystem = subsystem;
//        addRequirements(pollenShooterSubsystem);

    }


//    @Override
//    public void initialize() {
//        pollenShooterSubsystem.OpenGate();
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
//        pollenShooterSubsystem.stopOpenGate();
//    }


}

