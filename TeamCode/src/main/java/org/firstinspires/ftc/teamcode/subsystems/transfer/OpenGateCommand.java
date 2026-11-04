package org.firstinspires.ftc.teamcode.subsystems.transfer;

import com.arcrobotics.ftclib.command.CommandBase;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.CRServo;

import org.firstinspires.ftc.teamcode.subsystems.transfer.TransferSubsystem;


public class OpenGateCommand extends CommandBase {
    private TransferSubsystem transfer;

    public OpenGateCommand (TransferSubsystem subsystem) {
        this.transfer = subsystem;
        addRequirements(transfer);

    }


   @Override
   public void initialize() {
       transfer.openGate();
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

