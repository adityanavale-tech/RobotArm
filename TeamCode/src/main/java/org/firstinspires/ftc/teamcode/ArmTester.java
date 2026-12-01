package org.firstinspires.ftc.teamcode;


import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Servo;

@TeleOp
public class ArmTester extends LinearOpMode{ //Tester class build for FTC Dashboard
    public static double BASE_POS;
    public static double ARM1_POS;
    public static double ARM2_POS;
    public static double CLAW_POS;


    private Servo base;
    private Servo arm1;
    private Servo arm2;
    private Servo claw;

    @Override
    public void runOpMode() throws InterruptedException {
        base = hardwareMap.get(Servo.class, "base");
        arm1 = hardwareMap.get(Servo.class,"arm1");
        arm2 = hardwareMap.get(Servo.class, "arm2");
        claw = hardwareMap.get(Servo.class, "claw");


        waitForStart();
        while(opModeIsActive()){
            base.setPosition(BASE_POS);
            arm1.setPosition(ARM1_POS);
            arm2.setPosition(ARM2_POS);
            claw.setPosition(CLAW_POS);
        }
    }
}
