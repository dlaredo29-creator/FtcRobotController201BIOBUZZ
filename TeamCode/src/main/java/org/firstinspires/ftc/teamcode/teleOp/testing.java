package org.firstinspires.ftc.teamcode.teleOp;

import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.IMU;

@com.qualcomm.robotcore.eventloop.opmode.TeleOp(name = "testing")
public class testing extends OpMode {
    private DcMotor frontLeftMotor, backLeftMotor, frontRightMotor, backRightMotor;
    private DcMotor turnTable, intake, shooter, intake2;
    private IMU imu;
    @Override
    public void init() {
        frontLeftMotor = hardwareMap.get(DcMotor.class, "fLM");   //0
        backLeftMotor = hardwareMap.get(DcMotor.class, "bLM");    //1
        frontRightMotor = hardwareMap.get(DcMotor.class, "fRM");  //2
        backRightMotor = hardwareMap.get(DcMotor.class, "bRM");   //3
        turnTable = hardwareMap.get(DcMotor.class, "turn_Table"); //
        intake = hardwareMap.get(DcMotor.class, "intake");        //
        intake2 = hardwareMap.get(DcMotor.class,"intake2");       //
        shooter = hardwareMap.get(DcMotor.class, "shooty");       //

        frontLeftMotor.setDirection(DcMotor.Direction.REVERSE);
        backLeftMotor.setDirection(DcMotor.Direction.REVERSE);
        frontRightMotor.setDirection(DcMotor.Direction.FORWARD); // double-check: other right motor is REVERSE
        backRightMotor.setDirection(DcMotor.Direction.REVERSE);
        intake.setDirection(DcMotorSimple.Direction.REVERSE);
        turnTable.setDirection(DcMotorSimple.Direction.FORWARD);
        shooter.setDirection(DcMotorSimple.Direction.FORWARD);

        imu = hardwareMap.get(IMU.class, "imu");
        RevHubOrientationOnRobot orientation = new RevHubOrientationOnRobot(
                RevHubOrientationOnRobot.LogoFacingDirection.UP,
                RevHubOrientationOnRobot.UsbFacingDirection.FORWARD);
        imu.initialize(new IMU.Parameters(orientation));

        turnTable.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        turnTable.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        turnTable.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER); // still reads encoder

    }

    @Override
    public void loop() {
        if (gamepad1.a){
            turnTable.setPower(.5);
        } else if (gamepad1.dpad_down) {
            turnTable.setPower(0);
        }
        if (gamepad1.b){
            intake.setPower(.5);
        }
        else if (gamepad1.dpad_right){
            intake.setPower(0);
        }
        if (gamepad1.y){
            intake2.setPower(.5);
        } else if (gamepad1.dpad_up) {
            intake2.setPower(0);
            if (gamepad1.x){
                shooter.setPower(.5);
            }
            else if (gamepad1.dpad_left){
                shooter.setPower(0);
            }

        }

    }
}
