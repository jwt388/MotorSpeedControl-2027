// Copyright (c) 2026 Yet Another Software Suite
// SPDX-License-Identifier: LGPL-3.0-or-later

package first.robot.opmodes.utility;

import first.robot.Robot;
import org.wpilib.opmode.OpMode;
import org.wpilib.opmode.Utility;

/**
 * Utility mode for testing the Motor Speed Controller. The bindings and the drive default 
 * command are created when this opmode is selected and are removed when it exits.
 */
@Utility(name = "Motor Test")
public class MotorTest implements OpMode {
  /**
   * Creates the utility opmode. This constructor is called automatically by the OpModeRobot
   * framework when the opmode is selected on the driver station.
   *
   * @param robot The robot instance to control.
   */
  public MotorTest(Robot robot) {
    // Run the motor at the defined speed while the right or left trigger is held.
    robot.operatorController.a().whileTrue(robot.motor.runForward().withName("Motor: Run Forward"));
    robot.operatorController.b().whileTrue(robot.motor.runReverse().withName("Motor: Run Reverse"));

    // Set the default motor command to idle
    robot.motor.setDefaultCommand(
        robot.motor.idle().withName("Idle"));  }
}
