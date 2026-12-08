package org.firstinspires.ftc.teamcode.mechanisms;

import com.qualcomm.hardware.bosch.BNO055IMU;
import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.IMU;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;

public class Drivetrain {
    //All of our motors:
    private DcMotor frontLeftMotor, frontRightMotor, backLeftMotor, backRightMotor;

    //The IMU:
    private IMU imu;

    public void init(HardwareMap hwMap) {
        //Mapping out the code to the control hub:
        frontLeftMotor = hwMap.get(DcMotor.class, "FrontLeftWheel");
        frontRightMotor = hwMap.get(DcMotor.class, "FrontRightWheel");
        backLeftMotor = hwMap.get(DcMotor.class, "BackLeftWheel");
        backRightMotor = hwMap.get(DcMotor.class, "BackRightWheel");
        imu = hwMap.get(IMU.class, "imu");
        //Reversing ONLY the left motors:
        frontLeftMotor.setDirection(DcMotor.Direction.REVERSE);
        backLeftMotor.setDirection(DcMotor.Direction.REVERSE);

        //Setting the mode:
        frontLeftMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        frontRightMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        backLeftMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        backRightMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);


        //Set zero power behavior:
        frontLeftMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        frontRightMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        backLeftMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        backRightMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);


        //Setting up the IMU


        //HOPELESSLY---DESPERATELY need to fix this, HELP, fix direction of the control hub after 'LogoFacingDirection:'
        RevHubOrientationOnRobot RevOrientation = new RevHubOrientationOnRobot
                (RevHubOrientationOnRobot.LogoFacingDirection.UP,
                RevHubOrientationOnRobot.UsbFacingDirection.UP);
        imu.initialize(new IMU.Parameters(RevOrientation));
    }
    public void resetYaw() {
        imu.resetYaw();
    }

    public double getHeading(AngleUnit angleUnit) {
        return imu.getRobotYawPitchRollAngles()
                .getYaw();
    }

    //Setting the power
    public void setPowers(double frontLeftPower,
                          double frontRightPower,
                          double backLeftPower,
                          double backRightPower) {
        double maxPower = 1.0;
        double maxSpeed = 1.0;

        //Max power for each
        maxPower = Math.max(maxPower, Math.abs(frontLeftPower));

        maxPower = Math.max(maxPower, Math.abs(frontRightPower));

        maxPower = Math.max(maxPower, Math.abs(backLeftPower));

        maxPower = Math.max(maxPower, Math.abs(backRightPower));


        //Math for setting the power for each motor
        frontLeftMotor.setPower(maxSpeed * (frontLeftPower / maxPower));
        frontRightMotor.setPower(maxSpeed * (frontRightPower / maxPower));
        backLeftMotor.setPower(maxSpeed * (backLeftPower / maxPower));
        backRightMotor.setPower(maxSpeed * (backRightPower / maxPower));
    }

    //Driving Robot Relative (yuck)
    public void driveRobotRelative(
            double forward,
            double rotate,
            double right) {

        double frontLeftPower = forward + right + rotate;
        double frontRightPower = forward - right - rotate;
        double backLeftPower = forward - right + rotate;
        double backRightPower = forward + right - rotate;

        setPowers(
                frontLeftPower,
                frontRightPower,
                backLeftPower,
                backRightPower);
    }

    //Driving Field Relative
    public void driveFieldRelative(
            double forward,
            double rotate,
            double right) {
        double robotAngle = getHeading(AngleUnit.RADIANS);
        double theta = Math.atan2(forward, right);
        double r = Math.hypot(right, forward);
        theta = AngleUnit.normalizeRadians(theta - robotAngle);
        double newForward =
                r * Math.sin(theta);
        double newRight =
                r * Math.cos(theta);
        driveRobotRelative(newForward, newRight, rotate);
    }
}
