// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands;

import frc.robot.Constants.MotorSpeedConstants;
import frc.robot.subsystems.MotorSubsystem;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.Constants.motorState;

/** An example command that uses an example subsystem. */
public class WalkToPositionCommand extends Command {
  @SuppressWarnings({"PMD.UnusedPrivateField", "PMD.SingularField"})
  private final MotorSubsystem m_subsystem;

  private double m_target_position; 
  private double m_current_position; 
  private double m_position_tolerance;

  /**
   * Creates a new ExampleCommand.
   *
   * @param subsystem The subsystem used by this command.
   */
  public WalkToPositionCommand(MotorSubsystem subsystem) {
    m_subsystem = subsystem;
    // Use addRequirements() here to declare subsystem dependencies.
    addRequirements(subsystem);
  }

  // Called when the command is initially scheduled.
  @Override
  public void initialize() {
    m_target_position = SmartDashboard.getNumber("Target Position", 10.0); 
    m_position_tolerance = SmartDashboard.getNumber("Position Tolerance", 2.0);
  }

  // Called every time the scheduler runs while the command is scheduled.
  @Override
  public void execute() {
    m_subsystem.setmotorTargetPosition(m_target_position);
    m_subsystem.setMotorState(motorState.RUNNING);
  }

  // Called once the command ends or is interrupted.
  @Override
  public void end(boolean interrupted) {
    m_subsystem.setMotorState(motorState.STOPPED);
  }

  // Returns true when the command should end.
  @Override
  public boolean isFinished() {
    m_current_position=m_subsystem.getPosition();
    if (Math.abs(m_current_position-m_target_position)<m_position_tolerance) 
      return true; 
    else 
      return false;
  }
}
