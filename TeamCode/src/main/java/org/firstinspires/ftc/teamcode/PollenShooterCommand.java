package org.firstinspires.ftc.teamcode;

import java.util.List;
import com.arcrobotics.ftclib.command.CommandBase;
import org.firstinspires.ftc.teamcode.PollenShooterSubsystem;
import java.util.function.DoubleSupplier;

public class PollenShooterCommand extends CommandBase {
    private final PollenShooterSubsystem shooter;
    private final VisionSubsystem limelight;
    private int targetTagID;

    public PollenShooterCommand(PollenShooterSubsystem shooter, VisionSubsystem ll, int targetID) {
        this.shooter = shooter;
        this.limelight = ll;
        targetTagID = targetID;

        addRequirements(shooter);
        addRequirements(limelight);
    }
 
    @Override
    public void initialize() {
        //double distance = limelight.getDistanceFromTag();
        //shooter.runFlywheel(distance);
        
        

        // List<LLResultTypes.FiducialResult> fiducials = limelight.getDetectedTags;

        // LLResultTypes.FiducialResult targetTag = null;

        // for (LLResultTypes.FiducialResult tag : fiducials) {
        //     if (tag.getFiducialId() == targetTagID) {
        //         targetTag = tag;
        //         break;
        //     }
        // }
        
        // if (targetTag != null) {
        //   whatever code to distance
        // }

        
    }
}

