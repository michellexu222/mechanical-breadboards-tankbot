package org.firstinspires.ftc.teamcode.subsystems.transfer;

import com.arcrobotics.ftclib.command.CommandBase;
import com.qualcomm.robotcore.hardware.HardwareMap;


public class ReverseGateCommand extends CommandBase {
    private TransferSubsystem transfer;

    public ReverseGateCommand(HardwareMap hardwareMap, TransferSubsystem subsystem) {
        this.transfer = subsystem;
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
