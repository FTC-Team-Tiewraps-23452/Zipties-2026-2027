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
        telemetry.addData("status", "initializing");

        drivetrain = new Drivetrain(hardwareMap);

        telemetry.addData("status", "initialized");

        telemetry.update();

        waitForStart();
        runtime.reset();
        drivetrain.drive(0.4, 0);
        sleep(300);
        drivetrain.drive(0, 0);
        shooter.shoot();
        sleep(6000);

    }
}

