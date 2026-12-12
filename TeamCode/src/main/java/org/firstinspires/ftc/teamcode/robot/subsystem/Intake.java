package org.firstinspires.ftc.teamcode.robot.subsystem;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Intake {
    private DcMotor intakeMotor;
    public Intake(HardwareMap hardwareMap) {
        intakeMotor = hardwareMap.get(DcMotor.class, "intakeMotor");

    }

    //TODO verlaag intake snelheid
    public void intake () {
        intakeMotor.setPower(0.5);
    }

    public void stop () {
        intakeMotor.setPower(0);
    }
    public void outtake () {
        intakeMotor.setPower(-0.5);
    }
}
