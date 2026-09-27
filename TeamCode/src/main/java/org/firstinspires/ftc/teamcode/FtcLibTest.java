package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.arcrobotics.ftclib.command.CommandOpMode;

@TeleOp
public class FtcLibTest extends CommandOpMode{

    @Override
    public void initialize() {
        telemetry.addData("Status", "Initialized");
    }

    @Override
    public void run() {
        super.run();
        telemetry.update();
    }
}
