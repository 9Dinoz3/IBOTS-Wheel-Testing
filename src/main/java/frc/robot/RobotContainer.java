// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import frc.robot.Commands.RampSingleWheel;
import frc.robot.Commands.RotateWheel;
import frc.robot.Constants.OperatorConstants;
import frc.robot.Constants.driveConstants;
import frc.robot.Subsystems.WheelSubsystem;

public class RobotContainer {
  public static final CommandXboxController driver = new CommandXboxController(OperatorConstants.Driver);

  private final WheelSubsystem mWheelSubsystem = new WheelSubsystem();

  public static int selectedWheel = 1;

  public RobotContainer() {
    configureBindings();
  }

  private void configureBindings() {
    driver.a().onTrue(Commands.runOnce(() -> RobotContainer.selectedWheel = 1));
    driver.b().onTrue(Commands.runOnce(() -> RobotContainer.selectedWheel = 2));
    driver.x().onTrue(Commands.runOnce(() -> RobotContainer.selectedWheel = 3));
    driver.y().onTrue(Commands.runOnce(() -> RobotContainer.selectedWheel = 4));

    driver.rightTrigger().toggleOnTrue(new RampSingleWheel(driveConstants.driveSpeed, mWheelSubsystem));

    driver.rightBumper().whileTrue(new RotateWheel(driveConstants.rotateSpeed, mWheelSubsystem));
    driver.leftBumper().whileTrue(new RotateWheel(driveConstants.rotateSpeed * -1, mWheelSubsystem));
  }
  public Command getAutonomousCommand() {
    return Commands.print("No autonomous command configured");
  }
}
