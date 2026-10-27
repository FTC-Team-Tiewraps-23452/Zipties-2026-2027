package org.firstinspires.ftc.teamcode.robot.subsystem;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Storage {

    private final DcMotor MotorStorage;
    public Storage (HardwareMap hardwareMap){
        MotorStorage = hardwareMap.get(DcMotor.class, "StorageMotor");
        MotorStorage.setDirection(DcMotor.Direction.FORWARD);
        MotorStorage.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
    }
    public void setStoragePower (double power){
        MotorStorage.setPower(power);
    }
}
