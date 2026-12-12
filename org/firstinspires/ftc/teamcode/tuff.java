package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode; 
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp(name = "tuff")
public class tuff extends OpMode { 

   
    mechanismSubsystem mecha = new mechanismSubsystem();
    driveSubsystem drive = new driveSubsystem();

    @Override
    public void init() {       
        drive.init(hardwareMap);
        mecha.init(hardwareMap);
    }
    boolean fan = false;
    boolean reverseFan = false;
    boolean slowMode = false;
    double slowValue = 0;
    double pickedSlow = 90;
    boolean RBPressed = false; 
    boolean LBPressed = false;
    @Override
    public void loop() {
        
        double PowerY = -gamepad1.left_stick_y/1.5;
        double PowerX = gamepad1.right_stick_x/1.5;
        double Power4 = (gamepad1.right_trigger)/10;
        
        if (gamepad1.dpad_up) { // changes the value of slowing when slow mode is on
            pickedSlow = 90;
        } 
        if (gamepad1.dpad_right) {
            pickedSlow = 75;
        }
        if (gamepad1.dpad_down) {
            pickedSlow = 50;
        }
        if (gamepad1.dpad_right) {
            pickedSlow = 25;
        }
        
        if (gamepad1.left_bumper) {
            if (!LBPressed) {slowMode = !slowMode;}
            LBPressed = true;
            telemetry.addData("Slow mode",slowMode);
        } else {LBPressed = false;} // turns of slow mode for engine - slows down the speed by pickedSlow percent
        
       if (slowMode) { // 
           slowValue = pickedSlow;
       } else {
           slowValue = 0;
       }
        
        if (gamepad1.right_bumper) { // reverses fan when activated
            if (!RBPressed) {reverseFan = !reverseFan;}
            RBPressed = true;
            telemetry.addData("Reverse Fan", reverseFan);
        } else {
            RBPressed = false;
        }
        
        if (gamepad1.a) {
            fan = true;
        } else if (gamepad1.b) {
            fan = false;
        }
        if (fan) {
            if (reverseFan) {
                mecha.setMotor4(-0.2);}
            else {mecha.setMotor4(0.2);}
        }
        
        if (gamepad1.x) { // everything is stopped when pressed
            PowerY = 0;
            PowerX = 0;
            Power4 = 0;
            fan = false;
            }
            
        drive.setMotorSpeedRight((PowerY - PowerX)*(1-slowValue/100)); // 
        drive.setMotorSpeedLeft((PowerY+PowerX)*(1-slowValue/100));
        if (fan == false) {
            if (reverseFan) {
                mecha.setMotor4(-Power4);}
            else {mecha.setMotor4(Power4);}
        }
        
        
    }
}
