package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.Servo;

public class Rotation {

    Servo servo;
    double current = 0;
    double target = 0.8;
    double speed = 0.005;//How much ticks it moves each loop

    public Rotation(Servo servo){
        this.servo = servo;
        this.current = servo.getPosition();
        this.target = current;
    }
    public void setTarget(double target) {
        this.target = Math.max(0.0, Math.min(1.0, target));
    }

    public void update(){
        if(current<target){
            current += speed;
        } else if(current>target){
            current -= speed;
        }

        current = Math.max(0.0, Math.min(1.0, current));
        servo.setPosition(current);
    }
}
