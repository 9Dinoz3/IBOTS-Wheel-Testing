// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.Subsystems;

import java.util.function.DoubleSupplier;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.hardware.CANcoder;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.InvertedValue;
import com.ctre.phoenix6.signals.NeutralModeValue;

import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.wheelFourConstants;
import frc.robot.Constants.wheelOneConstants;
import frc.robot.Constants.wheelThreeConstants;
import frc.robot.Constants.wheelTwoConstants;

public class WheelSubsystem extends SubsystemBase {
  public static TalonFX wheelOneDriveMotor = new TalonFX(wheelOneConstants.driveMotorID);
  public static TalonFX wheelOneTurnMotor = new TalonFX(wheelOneConstants.turnMotorID);
  public static CANcoder wheelOneCANCoder = new CANcoder(wheelOneConstants.canCoderID);
  public static TalonFXConfiguration wheelOneDriveConfiguration = new TalonFXConfiguration();
  public static TalonFXConfiguration wheelOneTurnConfiguration = new TalonFXConfiguration();

  public static TalonFX wheelTwoDriveMotor = new TalonFX(wheelTwoConstants.driveMotorID);
  public static TalonFX wheelTwoTurnMotor = new TalonFX(wheelTwoConstants.turnMotorID);
  public static CANcoder wheelTwoCANCoder = new CANcoder(wheelTwoConstants.canCoderID);
  public static TalonFXConfiguration wheelTwoDriveConfiguration = new TalonFXConfiguration();
  public static TalonFXConfiguration wheelTwoTurnConfiguration = new TalonFXConfiguration();

  public static TalonFX wheelThreeDriveMotor = new TalonFX(wheelThreeConstants.driveMotorID);
  public static TalonFX wheelThreeTurnMotor = new TalonFX(wheelThreeConstants.turnMotorID);
  public static CANcoder wheelThreeCANCoder = new CANcoder(wheelThreeConstants.canCoderID);
  public static TalonFXConfiguration wheelThreeDriveConfiguration = new TalonFXConfiguration();
  public static TalonFXConfiguration wheelThreeTurnConfiguration = new TalonFXConfiguration();

  public static TalonFX wheelFourDriveMotor = new TalonFX(wheelFourConstants.driveMotorID);
  public static TalonFX wheelFourTurnMotor = new TalonFX(wheelFourConstants.turnMotorID);
  public static CANcoder wheelFourCANCoder = new CANcoder(wheelFourConstants.canCoderID);
  public static TalonFXConfiguration wheelFourDriveConfiguration = new TalonFXConfiguration();
  public static TalonFXConfiguration wheelFourTurnConfiguration = new TalonFXConfiguration();

  private static double lastRampTime = -1;
  
    /** Creates a new WheelSubsystem. */
    public WheelSubsystem() {
      configWheels();
    }

    @Override
    public void periodic() {
        SmartDashboard.putNumber("Wheel One Current", wheelOneDriveMotor.getStatorCurrent().getValueAsDouble());
        SmartDashboard.putNumber("Wheel Two Current", wheelTwoDriveMotor.getStatorCurrent().getValueAsDouble());
        SmartDashboard.putNumber("Wheel Three Current", wheelThreeDriveMotor.getStatorCurrent().getValueAsDouble());
        SmartDashboard.putNumber("Wheel Four Current", wheelFourDriveMotor.getStatorCurrent().getValueAsDouble());

        double rampTime = SmartDashboard.getNumber("Ramp Time", 2.0);
        SmartDashboard.putNumber("Ramp Time", rampTime);

        if (rampTime != lastRampTime) {
            setRampTime(rampTime);
            lastRampTime = rampTime;
        }
    }
  
  public static void driveWheel(DoubleSupplier percentSpeed, int wheel) {
    double target = percentSpeed.getAsDouble();

    switch (wheel) {
      case 1 -> wheelOneDriveMotor.set(target);
      case 2 -> wheelTwoDriveMotor.set(target);
      case 3 -> wheelThreeDriveMotor.set(target);
      case 4 -> wheelFourDriveMotor.set(target);
    }
  }

  public static void setWheelSpeed(double speed, int wheel) {
    switch (wheel) {
      case 1 -> wheelOneDriveMotor.set(speed);
      case 2 -> wheelTwoDriveMotor.set(speed);
      case 3 -> wheelThreeDriveMotor.set(speed);
      case 4 -> wheelFourDriveMotor.set(speed);
    }
  }

  public static void rotateTargetWheel(int wheel, double percentSpeed) {
    double speed = percentSpeed / 100;
    switch (wheel) {
      case 1 -> wheelOneTurnMotor.set(speed);
      case 2 -> wheelTwoTurnMotor.set(speed);
      case 3 -> wheelThreeTurnMotor.set(speed);
      case 4 -> wheelFourTurnMotor.set(speed);
    }
  }

  public static void setRampTime(double seconds) {

    wheelOneDriveConfiguration.OpenLoopRamps.DutyCycleOpenLoopRampPeriod = seconds;
    wheelTwoDriveConfiguration.OpenLoopRamps.DutyCycleOpenLoopRampPeriod = seconds;
    wheelThreeDriveConfiguration.OpenLoopRamps.DutyCycleOpenLoopRampPeriod = seconds;
    wheelFourDriveConfiguration.OpenLoopRamps.DutyCycleOpenLoopRampPeriod = seconds;

    wheelOneDriveMotor.getConfigurator().apply(wheelOneDriveConfiguration);
    wheelTwoDriveMotor.getConfigurator().apply(wheelTwoDriveConfiguration);
    wheelThreeDriveMotor.getConfigurator().apply(wheelThreeDriveConfiguration);
    wheelFourDriveMotor.getConfigurator().apply(wheelFourDriveConfiguration);
  }

  public static void stopAllWheels() {
    wheelOneDriveMotor.set(0);
    wheelTwoDriveMotor.set(0);
    wheelThreeDriveMotor.set(0);
    wheelFourDriveMotor.set(0);
  }

  public static void stopAllRotation() {
    wheelOneTurnMotor.set(0);
    wheelTwoTurnMotor.set(0);
    wheelThreeTurnMotor.set(0);
    wheelFourTurnMotor.set(0);
  }

  private static void configWheels() {
    wheelOneTurnMotor.setNeutralMode(NeutralModeValue.Brake);
    wheelOneDriveMotor.setNeutralMode(NeutralModeValue.Brake);

    wheelTwoTurnMotor.setNeutralMode(NeutralModeValue.Brake);
    wheelTwoDriveMotor.setNeutralMode(NeutralModeValue.Brake);
    
    wheelThreeTurnMotor.setNeutralMode(NeutralModeValue.Brake);
    wheelThreeDriveMotor.setNeutralMode(NeutralModeValue.Brake);

    wheelFourTurnMotor.setNeutralMode(NeutralModeValue.Brake);
    wheelFourDriveMotor.setNeutralMode(NeutralModeValue.Brake);

    wheelOneDriveConfiguration.MotorOutput.Inverted = InvertedValue.Clockwise_Positive;
    wheelTwoDriveConfiguration.MotorOutput.Inverted = InvertedValue.Clockwise_Positive;
    wheelThreeDriveConfiguration.MotorOutput.Inverted = InvertedValue.Clockwise_Positive;
    wheelFourDriveConfiguration.MotorOutput.Inverted = InvertedValue.Clockwise_Positive;

    wheelOneDriveConfiguration.OpenLoopRamps.DutyCycleOpenLoopRampPeriod = 2.0;
    wheelTwoDriveConfiguration.OpenLoopRamps.DutyCycleOpenLoopRampPeriod = 2.0;
    wheelThreeDriveConfiguration.OpenLoopRamps.DutyCycleOpenLoopRampPeriod = 2.0;
    wheelFourDriveConfiguration.OpenLoopRamps.DutyCycleOpenLoopRampPeriod = 2.0;

    wheelOneDriveMotor.getConfigurator().apply(wheelOneDriveConfiguration);
    wheelOneTurnMotor.getConfigurator().apply(wheelOneTurnConfiguration);

    wheelTwoDriveMotor.getConfigurator().apply(wheelTwoDriveConfiguration);
    wheelTwoTurnMotor.getConfigurator().apply(wheelTwoTurnConfiguration);

    wheelThreeDriveMotor.getConfigurator().apply(wheelThreeDriveConfiguration);
    wheelThreeTurnMotor.getConfigurator().apply(wheelThreeTurnConfiguration);

    wheelFourDriveMotor.getConfigurator().apply(wheelFourDriveConfiguration);
    wheelFourTurnMotor.getConfigurator().apply(wheelFourTurnConfiguration);
  }
}
