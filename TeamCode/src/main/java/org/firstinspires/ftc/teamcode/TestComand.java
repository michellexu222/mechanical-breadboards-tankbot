package org.firstinspires.ftc.teamcode;

import com.arcrobotics.ftclib.command.CommandBase;

public class TestComand extends CommandBase {

    private TestSubsystem motorSubsystem;
    public TestComand(TestSubsystem subsystem) {
        this.motorSubsystem = subsystem;
        addRequirements(motorSubsystem);
    }
}
