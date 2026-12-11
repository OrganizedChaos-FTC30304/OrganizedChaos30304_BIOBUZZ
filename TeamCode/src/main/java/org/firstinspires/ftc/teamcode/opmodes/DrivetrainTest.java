package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;



@TeleOp
public class DrivetrainTest extends OpMode {
    private DcMotor backLeft;
    private DcMotor backRight;
    private DcMotor frontLeft;
    private DcMotor frontRight;
    @Override
    public void init() {
        //Didn't ghost our motors here but these are our motors with configurations :))))
        backLeft = hardwareMap.get(DcMotor.class, "BackLeftWheel");
        backRight = hardwareMap.get(DcMotor.class, "BackRightWheel");
        frontLeft = hardwareMap.get(DcMotor.class, "FrontLeftWheel");
        frontRight = hardwareMap.get(DcMotor.class, "FrontRightWheel");

        backRight.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        backLeft.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        frontRight.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        frontLeft.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        backLeft.setDirection(DcMotor.Direction.REVERSE);
        frontLeft.setDirection(DcMotor.Direction.REVERSE);
    }

    @Override
    public void loop() {

        if(gamepad1.a) {
            frontRight.setPower(1.0);
        } else {
            frontRight.setPower(0.0);
        }

        if(gamepad1.b) {
            frontLeft.setPower(1.0);
        } else {
            frontLeft.setPower(0.0);
        }

        if(gamepad1.x) {
            backLeft.setPower(1.0);
        } else {
            backLeft.setPower(0.0);
        }

        if (gamepad1.y) {
            backRight.setPower(1.0);
        } else {
            backRight.setPower(0.0);
        }

        double FR_Ticks = frontRight.getCurrentPosition();
        double FL_Ticks = frontLeft.getCurrentPosition();
        double BR_Ticks = backRight.getCurrentPosition();
        double BL_Ticks = backLeft.getCurrentPosition();

        telemetry.addData("Front Right Motor Ticks", FR_Ticks);
        telemetry.addData("Front Right Motor Speed", frontRight.getPower());

        telemetry.addData("Front Left Motor Ticks", FL_Ticks);
        telemetry.addData("Front Left Motor Speed", frontLeft.getPower());

        telemetry.addData("Back Right Motor Ticks", BR_Ticks);
        telemetry.addData("Back Right Motor Speed", backRight.getPower());

        telemetry.addData("Back Left Motor Ticks", BL_Ticks);
        telemetry.addData("Back Left Motor Speed", backLeft.getPower());

    }
}
