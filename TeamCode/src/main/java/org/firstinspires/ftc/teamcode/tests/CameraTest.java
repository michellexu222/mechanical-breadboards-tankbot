package org.firstinspires.ftc.teamcode.tests;

import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.hardware.limelightvision.LLResultTypes;
import org.firstinspires.ftc.robotcore.external.navigation.Pose3D;

import java.util.List;

public class CameraTest extends LinearOpMode {
    private Limelight3A _limelight;
    private LLResult _result;
    @Override
    public void runOpMode() {
        waitForStart();
        _limelight = hardwareMap.get (
                     Limelight3A.class, "limelight");
        _limelight.pipelineSwitch(0);
        _limelight.start();
        while (opModeIsActive()) {
            
            _result = _limelight.getLatestResult();

            telemetry.addData("TX",getTX());
            telemetry.addData("TY",getTY());
            telemetry.addData("Tag",getTagID());

            telemetry.update();
            
        }
    }
    // Returns the ID number of the first detected AprilTag
    // Returns -1 if no AprilTag is currently being detected
    public int getTagID() {
        if (!hasTarget()) return -1;

        return _result.getFiducialResults()
                .get(0).getFiducialId();
    }
    public boolean hasTarget() {
        return _result != null && _result.isValid()
                && !_result.getFiducialResults().isEmpty();
    }
    // Returns the horizontal angle to the first detected AprilTag in degrees
    // Helps determine whether the robot needs to turn
    public double getTX() {
        if (!hasTarget()) return 0.0;

        return _result.getFiducialResults()
                .get(0).getTargetXDegrees();
    }

    // Returns the horizontal angle to the first detected AprilTag in degrees
    // Helps with estimating the target's distance vertically
    public double getTY() {
        if (!hasTarget()) return 0.0;

        return _result.getFiducialResults()
                .get(0).getTargetYDegrees();
    }

    // Returns the robot's estimated position and orientation on the field.
    public Pose3D getBotPose() {

        // Checks whether a vision result is available.
        if (_result == null || !_result.isValid()) {

            // Returns null when no pose result is available.
            return null;
        }

        return _result.getBotpose();
    }

    // Returns a list of everything the AprilTag detected in the latest result
    public List<LLResultTypes.FiducialResult>
    getDetectedTags() {

        // If there is no valid camera result, return empty list
        if (_result == null || !_result.isValid()) {
            return java.util.Collections.emptyList();
        }

        return _result.getFiducialResults();
    }
}

