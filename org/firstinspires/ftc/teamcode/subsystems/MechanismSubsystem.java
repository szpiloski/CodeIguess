package org.firstinspires.ftc.teamcode; 

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class MechanismSubsystem {
    private DcMotor motor4; 

    public void init(HardwareMap hwMap) {
        motor4 = hwMap.get(DcMotor.class, "motor01");
        motor4.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        motor4.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
    }

    public void setMotor4(double speed) {
        motor4.setPower(speed);
    }
  

}
