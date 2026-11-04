package org.firstinspires.ftc.teamcode.subsystems.transfer;

import com.arcrobotics.ftclib.command.CommandBase;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.CRServo;

import org.firstinspires.ftc.teamcode.subsystems.TransferSubsystem;


public class ReverseGateCommand extends CommandBase {
    private TransferSubsystem transfer;

    public ReverseGateCommand (HardwareMap hardwareMap, TransferSubsystem subsystem) {
        this.transfer = subsystem;
        addRequirements(transfer);

    }

@Override
    public void initialize() {
        
    transfer.reverseGate();
    }

    @Override
    public boolean isFinished() {
        return false;
    }

    @Override
    public void end(boolean interrupted) {
        transfer.stopGate();
    }
 

}
