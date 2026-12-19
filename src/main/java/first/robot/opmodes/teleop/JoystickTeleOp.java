// Copyright (c) 2026 Yet Another Software Suite
// SPDX-License-Identifier: LGPL-3.0-or-later

package first.robot.opmodes.teleop;

import first.robot.Robot;
import org.wpilib.opmode.OpMode;
import org.wpilib.opmode.Teleop;

/**
 * Teleop for the Motor Speed Controller. The bindings and the drive default command are created when
 * this opmode is selected and are removed when it exits.
 */
@Teleop(name = "Joystick Teleop")
public class JoystickTeleOp implements OpMode {
  /**
   * Creates the teleop opmode. This constructor is called automatically by the OpModeRobot
   * framework when the opmode is selected on the driver station.
   *
   * @param robot The robot instance to control.
   */
  public JoystickTeleOp(Robot robot) {
    // Run the motor at the defined speed while the right or left trigger is held.
    robot.operatorController.a().whileTrue(robot.motor.runForward().withName("Motor: Run Forward"));
    robot.operatorController.b().whileTrue(robot.motor.runReverse().withName("Motor: Run Reverse"));

    // Set the default motor command to control via the joystick
    robot.motor.setDefaultCommand(
        robot.motor.getJoystickCommand(robot.operatorController).withName("Joystick Control"));  }
}
