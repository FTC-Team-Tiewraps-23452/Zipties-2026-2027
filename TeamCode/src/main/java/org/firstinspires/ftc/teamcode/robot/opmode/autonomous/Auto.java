package org.firstinspires.ftc.teamcode.robot.opmode.autonomous;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.robot.subsystem.*;

@Autonomous(name="main Auto", group="Autonomous")
public class Auto extends LinearOpMode {
    Drivetrain drivetrain;
    Intake intake;
    Shooter shooter;
    Storage storage;

    private final ElapsedTime runtime = new ElapsedTime();

    @Override
    public void runOpMode() throws InterruptedException {
        long startTime = System.nanoTime();
        telemetry.addData("status", "initializing");

        drivetrain = new Drivetrain(hardwareMap);
        shooter = new Shooter(hardwareMap);
        storage = new Storage(hardwareMap);
        intake = new Intake(hardwareMap);

        telemetry.addData("status", "initialized");

        telemetry.update();

        waitForStart();
        runtime.reset();
        shooter.shoot();
        drivetrain.drive(0.4, 0);
        sleep(300);
        drivetrain.drive(0, 0);
        sleep(500);
        while((System.nanoTime() - startTime) < 7e9){
            telemetry.addData("Shooter velocity (tps)", shooter.getVelocity());
            telemetry.update();
        if (shooter.getVelocity() >= 1180 && shooter.getVelocity() <= 1220) {
            storage.storage();
            intake.intake();
        } else {
            storage.stop();
            intake.stop();
        }}
        sleep(6000);
        shooter.stop();
        //TODO: Deze waardes moeten getuned worden op een echt veld
        drivetrain.drive(0.4, 0);
        sleep(4500);
        drivetrain.drive(0, -0.4);
        sleep(600);
        drivetrain.drive(0.43, 0);
        sleep(1500);
        drivetrain.drive(0, 0);
    }
}

