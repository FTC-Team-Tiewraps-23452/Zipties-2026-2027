package org.firstinspires.ftc.teamcode.robot.subsystem;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Intake {

    private final DcMotor Intakedrive;
    public Intake(HardwareMap hardwareMap) {
    Intakedrive = hardwareMap.get(DcMotor.class, "intakeMotor");
    Intakedrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
    Intakedrive.setMode(DcMotor.RunMode.RUN_USING_ENCODER); }


    public void setIntakePower(double intakepower){
    Intakedrive.setPower(intakepower);

    }
}
