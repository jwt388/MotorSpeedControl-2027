// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package first.robot;

import org.wpilib.framework.OpModeRobot;
import org.wpilib.hardware.bus.CANPort;
import org.wpilib.hardware.power.PowerDistribution;
import org.wpilib.telemetry.Telemetry;

import first.robot.Constants.OIConstants;
import first.robot.subsystems.MotorSubsystem;
import first.sim.RobotModel;

import org.wpilib.command2.CommandScheduler;
import org.wpilib.command2.button.CommandXboxController;

/**
 * The VM is configured to automatically run this class, and to call the
 * functions corresponding to
 * each mode, as described in the TimedRobot documentation. If you change the
 * name of this class or
 * the package after creating this project, you must also update the
 * build.gradle file in the
 * project.
 */
public class Robot extends OpModeRobot {
  private final DataLogging datalog;

  // The robot's mechanisms
  public final PowerDistribution pdp = new PowerDistribution(CANPort.CAN_S0);
  public final MotorSubsystem motor = new MotorSubsystem();

  // The driver's controller
  public final CommandXboxController operatorController =
      new CommandXboxController(OIConstants.OPERATOR_CONTROLLER_PORT);

  // Create the motor subsystem.
  
  /**
   * {@code Robot} Robot constructor. It is used to create the robot
   * container, and can optionally be used for any initialization code.
   */
  public Robot() {

    // Initialize the data logging.
    datalog = DataLogging.getInstance();

    // Print our splash screen info.
    Splash.printAllStatusFiles();

    // Keep the drive stopped whenever nothing else is driving it. The teleop opmode replaces this
    // with operator control while it is running.
    motor.setDefaultCommand(motor.idle());
  }

  /**
   * {@code robotPeriodic} called every 20 ms, no matter the mode. Use this for
   * items like
   * diagnostics that you want ran during disabled, autonomous, teleoperated and
   * test.
   *
   * <p>
   * This runs after the mode specific periodic functions, but before LiveWindow
   * and
   * SmartDashboard integrated updating.
   */
  @Override
  public void robotPeriodic() {
    datalog.startLoopTime();

    // xxxxxxxxxxxxx xxxxxxxxxxxxx xxxxxxxxxx xxxxxxxxxxxx xxxxxxxxx xxxxxx xxxxxxx xxxxxxx xxxx xxxxxx 
    // Runs the Scheduler. This is responsible for polling buttons, adding
    // newly-scheduled commands,
    // running already-scheduled commands, removing finished or interrupted
    // commands, and running
    // subsystem periodic() methods. This must be called from the robot's periodic
    // block in order
    // for anything in the Command-based framework to work.
    CommandScheduler.getInstance().run();

    // Put subsystems to telemetry.
    Telemetry.log("Motor Subsystem", motor);
    Telemetry.log("PDP", pdp);
       motor.periodic();

    // Must be at the end of robotPeriodic
    datalog.periodic();
  }

  /** This function is called once each time the robot enters Disabled mode. */
  @Override
  public void disabledInit() {

    if (isSimulation() && simModel != null) {
      simModel.reset();
    }

    motor.disableMotor();
  }

  @Override
  public void disabledPeriodic() {
    // Add code to run repeatedly while disabled.
    datalog.startLoopTime();
  }

  /*
   * This set of functions is for simulation support only, and is not called on
   * the real robot. Put plant-model related functionality here. For training
   * purposes, students should not have to modify this functionality.
   */

  // Simple robot plant model for simulation purposes
  RobotModel simModel;

  /** This function is called once when the robot is first started up. */
  @Override
  public void simulationInit() {

    // Add code to run when the robot is initialized during simulations.
    simModel = new RobotModel(this);
  }

  /** This function is called periodically whilst in simulation. */
  @Override
  public void simulationPeriodic() {
    // Add code to run repeatedly during simulations.
    if (isSimulation() && simModel != null) {
      simModel.update();
    }
  }
}
