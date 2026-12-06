package org.firstinspires.ftc.teamcode.opmodes;

//Normal OpMode imports:

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

//Our classes that we are importing from mechanisms:

import org.firstinspires.ftc.teamcode.mechanisms.Drivetrain;
import org.firstinspires.ftc.teamcode.mechanisms.Intake;
import org.firstinspires.ftc.teamcode.mechanisms.Passthrough;
import org.firstinspires.ftc.teamcode.mechanisms.Shooter;

@TeleOp

public class OpModeV1 extends OpMode {

    //Our classes
    private Drivetrain drivetrain = new Drivetrain();
    private Intake intake = new Intake();
    private Passthrough passthrough = new Passthrough();
    private Shooter shooter = new Shooter();


    @Override
    public void init() {
        drivetrain.init(hardwareMap);
        intake.init(hardwareMap);
        passthrough.init(hardwareMap);
        shooter.init(hardwareMap);
        telemetry.addData("Set-up", "Successfully initialized");
    }


    @Override
    public void loop() {
        //Controlling the passthrough
        if (gamepad2.a) {
            passthrough.forwardBelt();
        } else if (gamepad2.b) {
            passthrough.reverseBelt();
        } else{
            passthrough.stopBelt();
        }


        //Controlling the intake
        if(gamepad2.right_bumper) {
            intake.intake();
        } else if(gamepad2.left_bumper) {
            intake.reverse();
        } else{
            intake.stop();
        }

        
    }
}
