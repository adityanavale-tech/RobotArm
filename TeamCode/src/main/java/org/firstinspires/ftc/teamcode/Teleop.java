package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.Servo;

public class Teleop extends LinearOpMode {
    public Servo servo;
    @Override
    public void runOpMode() throws InterruptedException {

        servo = hardwareMap.get(Servo.class, "base");
        Rotation rotation = new Rotation(servo);
        waitForStart();
        while(opModeIsActive()){
            rotation.Rotate(1.0);
        }
    }
}
