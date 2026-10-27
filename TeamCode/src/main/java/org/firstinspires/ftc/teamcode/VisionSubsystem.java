package org.firstinspires.ftc.teamcode;

import com.arcrobotics.ftclib.command.SubsystemBase;
import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.LLResultTypes;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.hardware.HardwareMap;
import org.firstinspires.ftc.robotcore.external.navigation.Pose3D;

import java.util.List;

public class VisionSubsystem extends SubsystemBase {
    private final Limelight3A limelight;
    private LLResult result;
    public VisionSubsystem (HardwareMap hardwareMap) {
        limelight = hardwareMap.get (
                Limelight3A.class, "limelight"
        );

        limelight.pipelineSwitch(0);
        limelight.start();
    }

    @Override

    // FTCLib calls periodic() repeatedly while the command runs
    // This updates stored results with latest camera information
    public void periodic() {
        result = limelight.getLatestResult();
    }

    // Returns true if the latest result contains at least one AprilTag
    public boolean hasTarget() {
        return result != null && result.isValid()
                && !result.getFiducialResults().isEmpty();
    }

    // Returns the ID number of the first detected AprilTag
    // Returns -1 if no AprilTag is currently being detected
    public int getTagID() {
        if (!hasTarget()) return -1;

        return result.getFiducialResults()
                .get(0).getFiducialId();
    }

    // Returns the horizontal angle to the first detected AprilTag in degrees
    // Helps determine whether the robot needs to turn
    public double getTX() {
        if (!hasTarget()) return 0.0;

        return result.getFiducialResults()
                .get(0).getTargetXDegrees();
    }

    // Returns the vertical angle to the first detected AprilTag in degrees
    // Helps with estimating the target's distance vertically
    public double getTY() {
        if (!hasTarget()) return 0.0;

        return result.getFiducialResults()
                .get(0).getTargetYDegrees();
    }
    public double getDistance(double targetXDegrees, double targetYDegrees){
        double CAMERA_HEIGHT = 12.0;
        double CAMERA_HEIGHT = 12.0;
        double TARGET_HEIGHT = 48.0;
        double CAMERA_MOUNT_ANGLE = 16.0;
        if (!hasTarget()) return -1;

        LLResult result = limelight.getLatestResult();
        if (result != null && result.isValid()) {
            // 1. Get the current vertical offset from the network tables
            double ty = getTY();

            // 2. Sum the mount angle and the target offset angle
            double totalAngleDegrees = CAMERA_MOUNT_ANGLE + ty;

            // 3. Convert the total angle to radians (Math.tan requires radians)
            double totalAngleRadians = Math.toRadians(totalAngleDegrees);

            // 4. Calculate and return the floor distance
            double heightDifference = TARGET_HEIGHT - CAMERA_HEIGHT;
            double distance = heightDifference / Math.tan(totalAngleRadians);
        }

        return distance; // lets see if this is there after commit

    }

    // Returns the robot's estimated position and orientation on the field.
    public Pose3D getBotPose() {

        // Checks whether a vision result is available.
        if (result == null || !result.isValid()) {

            // Returns null when no pose result is available.
            return null;
        }

        return result.getBotpose();
    }

    // Returns a list of everything the AprilTag detected in the latest result
    public List<LLResultTypes.FiducialResult>
    getDetectedTags() {

        // If there is no valid camera result, return empty list
        if (result == null || !result.isValid()) {
            return java.util.Collections.emptyList();
        }

        return result.getFiducialResults();
    }

    public void stop() {
        limelight.stop();
    }
    public double getTargetVelocity() {
        if (!hasTarget()) {
            return 0.0;
        }

    }
}
