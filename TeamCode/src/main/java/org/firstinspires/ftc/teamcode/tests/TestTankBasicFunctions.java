package org.firstinspires.ftc.teamcode.tests;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.hardware.CRServo;

@TeleOp
public class TestTankBasicFunctions extends LinearOpMode {

    private DcMotor intakeMotor;
    private DcMotor shootMotor;
    private DcMotor leftDrive;
    private DcMotor rightDrive;
    private CRServo feederServo;
    private Servo pusherServo;

    @Override
    public void runOpMode() {
        intakeMotor = hardwareMap.get(DcMotor.class, "intake_motor");
        shootMotor = hardwareMap.get(DcMotor.class, "shooter_motor");
        leftDrive = hardwareMap.get(DcMotor.class, "left_wheel_motor");
        rightDrive = hardwareMap.get(DcMotor.class, "right_wheel_motor");
        feederServo = hardwareMap.get(CRServo.class, "feeder_servo");
        pusherServo = hardwareMap.get(Servo.class, "pusher_servo");


        leftDrive.setDirection(DcMotor.Direction.FORWARD);
        rightDrive.setDirection(DcMotorSimple.Direction.REVERSE);

        telemetry.addData("Status", "Initialized");
        telemetry.update();

        waitForStart();

        while (opModeIsActive()) {
            leftDrive.setPower(-gamepad1.left_stick_y);
            rightDrive.setPower(-gamepad1.right_stick_y);

            if (gamepad1.a) {
                intakeMotor.setPower(0.7);
            }

            if (gamepad1.b) {
                shootMotor.setPower(0.7);
            }

            if (gamepad1.y) {
                feederServo.setPower(1);
            }
            

            if (gamepad1.x) {
                feederServo.setPower(-1);
            }
        }

    }
}
