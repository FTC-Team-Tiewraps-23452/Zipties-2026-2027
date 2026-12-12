package org.firstinspires.ftc.teamcode.robot.opmode.autonomous;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.robot.subsystem.Drivetrain;
import org.firstinspires.ftc.teamcode.robot.subsystem.Intake;
import org.firstinspires.ftc.teamcode.robot.subsystem.Shooter;
import org.firstinspires.ftc.teamcode.robot.subsystem.Storage;

@Autonomous(name="AutoPark", group="Autonomous")
public class AutoPark extends LinearOpMode {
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

        drivetrain.drive(0.4, 0);
        sleep(200);
        drivetrain.drive(0, -0.4);
        sleep(600);
        drivetrain.drive(0.43, 0);
        sleep(1000);
        drivetrain.drive(0, 0);
    }
}

