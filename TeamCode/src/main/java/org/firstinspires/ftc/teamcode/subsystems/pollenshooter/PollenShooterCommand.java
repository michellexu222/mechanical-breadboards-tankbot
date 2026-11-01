package org.firstinspires.ftc.teamcode.subsystems.pollenshooter;

import com.arcrobotics.ftclib.command.CommandBase;

import org.firstinspires.ftc.teamcode.subsystems.vision.VisionSubsystem;

public class PollenShooterCommand extends CommandBase {
    private final PollenShooterSubsystem shooter;
    private final VisionSubsystem limelight;
    private final int targetTagID;

    public PollenShooterCommand(PollenShooterSubsystem shooter, VisionSubsystem ll, int targetID) {
        this.shooter = shooter;
        this.limelight = ll;
        targetTagID = targetID;

        addRequirements(shooter);
        addRequirements(limelight);
    }
 
    @Override
    public void initialize() {
        double ty = limelight.getTY(targetTagID);
        shooter.runFlywheel(ty);
        
    }

    @Override
    public boolean isFinished() {return false;}

    @Override
    public void end(boolean interrupted) {
        shooter.stopFlywheel();
    }
}

