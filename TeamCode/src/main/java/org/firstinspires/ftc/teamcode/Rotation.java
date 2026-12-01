
package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.Servo;

public class Rotation {

    private Servo servo;

    private double current;
    private double speed = 0.005; // Position increment per loop

    public Rotation(Servo servo) {
        this.servo = servo;
        this.current = servo.getPosition();
    }

    public void Rotate(double pose) {

        // Keep target within servo range
        pose = Math.max(0.0, Math.min(1.0, pose));

        // Gradually approach target position
        if (current < pose) {
            current = Math.min(current + speed, pose);
        } else if (current > pose) {
            current = Math.max(current - speed, pose);
        }
        servo.setPosition(current);
    }
}