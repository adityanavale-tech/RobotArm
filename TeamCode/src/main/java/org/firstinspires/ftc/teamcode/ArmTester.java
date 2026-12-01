package org.firstinspires.ftc.teamcode;


import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Servo;

@TeleOp
public class ArmTester extends LinearOpMode{ //Tester class build for FTC Dashboard
    public static double basePose;
    public static double arm1Pose;
    public static double arm2Pose;
    public static double arm3Pose;


    private Servo base;
    private Servo arm1;
    private Servo arm2;
    private Servo claw;

    @Override
    public void runOpMode() throws InterruptedException {

    }
}
