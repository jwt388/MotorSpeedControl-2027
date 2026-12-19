// Copyright (c) 2026 Yet Another Software Suite
// SPDX-License-Identifier: LGPL-3.0-or-later

package first.robot.opmodes.auto;

import first.robot.Robot;
import org.wpilib.command2.Command;
import org.wpilib.command2.Commands;
import org.wpilib.command2.button.Trigger;
import org.wpilib.driverstation.RobotState;
import org.wpilib.opmode.Autonomous;
import org.wpilib.opmode.OpMode;

/**
 * The KitBot's example autonomous: drive forward briefly, then spin up and
 * launch fuel.
 */
@Autonomous(name = "Example Auto")
public class ExampleAuto implements OpMode {
  private final Trigger enabled = new Trigger(RobotState::isEnabled);

  /**
   * Creates the autonomous opmode. This constructor is called automatically by
   * the OpModeRobot
   * framework when the opmode is selected on the driver station.
   *
   * @param robot The robot instance to control.
   */
  public ExampleAuto(Robot robot) {
    // Run the routine once the robot is enabled. It is canceled when the opmode
    // exits.
    enabled.onTrue(exampleAuto(robot));
  }

  // Example autonomous command which prints a message.
  private static Command exampleAuto(Robot robot) {
    return Commands.print("Example Auto: Starting")
        .withName("Example Auto");
  }
}
