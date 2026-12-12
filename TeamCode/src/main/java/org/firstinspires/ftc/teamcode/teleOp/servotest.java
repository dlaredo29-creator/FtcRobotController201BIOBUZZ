package org.firstinspires.ftc.teamcode.teleOp;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.Servo;

public class servotest extends OpMode {
    public Servo servo;
    @Override
    public void init() {
        servo = hardwareMap.get(Servo.class,"servo");
        servo.setDirection(Servo.Direction.FORWARD);
    }

    @Override
    public void loop() {
 if (gamepad1.a){
    servo.setPosition(.25);
} else if (gamepad1.b) {
    servo.setPosition(.50);
} else if (gamepad1.x) {
    servo.setPosition(.75);
} else if (gamepad1.y) {
    servo.setPosition(1);
} else if (gamepad1.dpad_up){
     servo.setPosition(0);
    }
}
}
