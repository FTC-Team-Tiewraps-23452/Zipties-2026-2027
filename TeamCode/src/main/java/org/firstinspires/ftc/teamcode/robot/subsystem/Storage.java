package org.firstinspires.ftc.teamcode.robot.subsystem;

import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Storage {

    private final CRServo ServoTop;
    public Storage (HardwareMap hardwareMap){
        ServoTop = hardwareMap.get(CRServo.class, "StorageServo");
        ServoTop.setDirection(CRServo.Direction.FORWARD);
    }
    public void setStoragePower (double power){
        ServoTop.setPower(power);
    }
}
