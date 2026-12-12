/*package org.firstinspires.ftc.teamcode.commands;

import com.qualcomm.robotcore.eventloop.opmode.OpMode; 
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp(name = "tuff")
public class tuff extends OpMode { 

   
    driveSubsystem robot = new driveSubsystem();

    @Override
    public void init() {
        robot.init(hardwareMap);
    }
    boolean slowMode = false;
    double slowValue = 0;
    double pickedSlow = 90;
    boolean LBPressed = false;
    @Override
    public void loop() {
        
        double PowerY = -gamepad1.left_stick_y/1.5;
        double PowerX = gamepad1.right_stick_x/1.5;
        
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
  
        if (gamepad1.x) { // everything is stopped when pressed
              PowerY = 0;
              PowerX = 0;
         }
            
        robot.setMotorSpeedRight((PowerY - PowerX)*(1-slowValue/100)); // 
        robot.setMotorSpeedLeft((PowerY+PowerX)*(1-slowValue/100));
       
        
        
    }
}
*/ // TBA
