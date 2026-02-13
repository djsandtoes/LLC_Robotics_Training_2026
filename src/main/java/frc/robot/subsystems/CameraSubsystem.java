// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import frc.robot.LimelightHelpers;

public class CameraSubsystem extends SubsystemBase {
  double tx, ty, ta, txnc, tync;
  boolean hasTarget;

  public CameraSubsystem() {


    //SmartDashboard.putNumber("Servo Angle",0);

    }
/*
  public void SetServoAngle (double angle) {
    myServo.setAngle(angle);
  }
  public double GetServoAngle () {
    return myServo.getAngle();
  }

  public Command SetServo(double angle) {
    return runOnce(() -> SetServoAngle(angle));
  }
*/
  
  @Override
  public void periodic() {
    // Referencing code from: https://docs.limelightvision.io/docs/docs-limelight/apis/limelight-lib

    // Basic targeting data
    tx = LimelightHelpers.getTX("");  // Horizontal offset from crosshair to target in degrees
    ty = LimelightHelpers.getTY("");  // Vertical offset from crosshair to target in degrees
    ta = LimelightHelpers.getTA("");  // Target area (0% to 100% of image)
    hasTarget = LimelightHelpers.getTV(""); // Do you have a valid target?

    txnc = LimelightHelpers.getTXNC("");  // Horizontal offset from principal pixel/point to target in degrees
    tync = LimelightHelpers.getTYNC("");  // Vertical  offset from principal pixel/point to target in degrees

    SmartDashboard.putBoolean("April Tag Seen",hasTarget);
    SmartDashboard.putNumber("Horizonal offset",tx);
    SmartDashboard.putNumber("Vertical offset",ty);

  }

  @Override
  public void simulationPeriodic() {
    // This method will be called once per scheduler run during simulation
  }
}
