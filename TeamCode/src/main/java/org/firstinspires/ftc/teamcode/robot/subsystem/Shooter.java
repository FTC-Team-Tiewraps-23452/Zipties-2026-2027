package org.firstinspires.ftc.teamcode.robot.subsystem;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Shooter {

    private final DcMotor Shooterdrive;
    public Shooter (HardwareMap hardwareMap) {
    Shooterdrive = hardwareMap.get(DcMotor.class, "ShooterMotor");
    Shooterdrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
    Shooterdrive.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
    }
    public void setShooterPower(double shooterpower){
        Shooterdrive.setPower(shooterpower);
    }
}
