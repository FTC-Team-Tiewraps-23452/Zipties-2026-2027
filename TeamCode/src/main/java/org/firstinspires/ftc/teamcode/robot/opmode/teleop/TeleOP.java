package org.firstinspires.ftc.teamcode.robot.opmode.teleop;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.robot.subsystem.*;
@TeleOp(name = "main TeleOP", group = "TeleOp")
public class TeleOP extends OpMode {
    Drivetrain drivetrain;
    Shooter shooter;
    Storage storage;
    Intake intake;

    @Override
    public void init() {
        telemetry.addData("Status", "Initializing");

        drivetrain  = new Drivetrain(hardwareMap);
        shooter = new Shooter(hardwareMap);
        storage = new Storage(hardwareMap);
        intake = new Intake(hardwareMap);

        telemetry.addData("Status", "Initialized");
    }

    @Override
    public void loop() {
        if ( Math.abs(gamepad1.left_stick_y) > 0.1){
            drivetrain.setDrivePower(gamepad1.left_stick_y);
        } else if (Math.abs(gamepad1.right_stick_x) > 0.1) {
            drivetrain.setRotationPower(gamepad1.right_stick_x, -gamepad1.right_stick_x);
        } else {
            drivetrain.setDrivePower(0);
        }
        if (gamepad1.right_trigger_pressed = true){
            shooter.setShooterPower(0.75);
            storage.setStoragePower(0.8);
        }

        if (gamepad1.left_trigger_pressed = true){
            intake.setIntakePower(0.2);
        }

}}
