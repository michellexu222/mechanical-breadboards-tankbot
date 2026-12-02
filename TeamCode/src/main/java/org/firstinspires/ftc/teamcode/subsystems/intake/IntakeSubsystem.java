package org.firstinspires.ftc.teamcode.subsystems.intake;

import com.arcrobotics.ftclib.command.SubsystemBase;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;

// A subsystem encapsulates particular hardware (motors/sensors/servos) of the robot that go together. They have the tools used by commands to do stuff.
public class IntakeSubsystem extends SubsystemBase {

    // declare motors, servos, sensors, etc. here. A particular piece of hardware should only belong to one subsystem
    // Usually, we declare them as private final variables so they can only be set in the constructor and not accidentally changed later
    private final DcMotor intakeMotor;
    private final Telemetry telemetry;
    private boolean isRunning = false;

    // Constructor - if we want to use any motors/servos/sensors, we need to pass in hardwareMap as a parameter as hardwareMap is only accessible in the CommandOpMode;
    // if we want to send telemetry data, we similarly need to pass in telemetry as a parameter
    public IntakeSubsystem(HardwareMap hardwareMap, Telemetry telemetry) {
        this.intakeMotor = hardwareMap.get(DcMotor.class, "intake_motor"); // instantiate the motor using hardwareMap and the motor's name in the config file on driverhub
        this.telemetry = telemetry; // store the telemetry object (that is passed in as a parameter) so we can send telemetry data from this subsystem
    }

    // Next, we can write methods to control the motors/servos/sensors in this subsystem. These methods will be called by commands to perform actions.
    public void setIntakePower(double power) {
        intakeMotor.setPower(power);
        isRunning = (power != 0);
    }

    public void toggleIntake() {
        if (isRunning) {
            stopIntake();
        } else {
            setIntakePower(-1.0);
            isRunning = true;
        }
    }
    public void stopIntake() { // method to stop the intake motor

        intakeMotor.setPower(0);
        isRunning = false;
    }

    public void runOuttake() {
        intakeMotor.setPower(1);
    }
    // The periodic method is called repeatedly while the op mode is active, as long as the subsystem is registered with the command scheduler.
    // Put any code here that you want to run repeatedly, such as sending telemetry data or checking sensor values.
    public boolean isIntakeOn() {return isRunning; }
    @Override
    public void periodic() {
        telemetry.addData("Motor Power", intakeMotor.getPower()); // send telemetry data for the motor's power level
        // note: we do not call telemetry.update() in subsystems since it is already called in the run() method of the CommandOpMode; we can simply just add data
    }
}

