package frc.robot;

// Forked from FRC Team 2832 "The Livonia Warriors"

import org.wpilib.util.datalog.DataLog;
import org.wpilib.util.datalog.DoubleLogEntry;
import org.wpilib.system.DataLogManager;
import org.wpilib.driverstation.MatchState;
import org.wpilib.driverstation.RobotState;
import org.wpilib.driverstation.Alliance;
import org.wpilib.driverstation.MatchType;
import org.wpilib.driverstation.DriverStationErrors;
import org.wpilib.hardware.power.PowerDistribution;
import org.wpilib.system.RobotController;
import org.wpilib.system.Timer;
import org.wpilib.smartdashboard.SmartDashboard;

/** The DataLogging class contains all the logic for using telemetry. */
@java.lang.SuppressWarnings("java:S6548")
public class DataLogging {

  private DoubleLogEntry loopTime;
  private double startTime;
  private boolean everBrownout = false;

  private DataLogging() {
    // Starts recording to data log
    DataLogManager.start();
    final DataLog log = DataLogManager.getLog();

    // Record both DS control and joystick data. To
    DriverStation.startDataLog(DataLogManager.getLog(), Constants.LOG_JOYSTICK_DATA);

    DataLogManager.log(String.format("Brownout Voltage: %f", RobotController.getBrownoutVoltage()));
    loopTime = new DoubleLogEntry(log, "/robot/LoopTime");
  }

  private static class InstanceHolder {
    private static final DataLogging instance = new DataLogging();
  }

  /**
   * Gets the datalogging Singleton object.
   *
   * @return DataLogging
   */
  public static DataLogging getInstance() {
    return InstanceHolder.instance;
  }

  /**
   * Runs at each loop slice.. This method should be called in the robotPeriodic method in
   * Robot.java. the code must be the last thing in the method.
   *
   * <pre>{@code
   * //must be at end
   * datalog.periodic();
   * }</pre>
   */
  public void periodic() {

    if (RobotController.isBrownedOut()) {
      everBrownout = true;
    }

    SmartDashboard.putNumber("Batt Volt", RobotController.getBatteryVoltage());
    SmartDashboard.putBoolean("Brown Out", RobotController.isBrownedOut());
    SmartDashboard.putBoolean("Ever Browned Out", getEverBrownOut());

    if (Constants.LOOP_TIMING_LOG) {
      loopTime.append(Timer.getTimestamp() - startTime);
    }
  }

  /**
   * Called from robot.java immediately after the robotContainer is created.
   *
   * @param robotContainer The robotContainer just constructed.
   */
  public void dataLogRobotContainerInit(RobotContainer robotContainer) {

    PowerDistribution pdp = robotContainer.getPdp();

    // Add hardware sendables here
    SmartDashboard.putData("PDP", pdp);

    // Log configuration info here
    DataLogManager.log(String.format("PDP Can ID: %d", pdp.getModule()));
  }

  public void startLoopTime() {
    startTime = Timer.getTimestamp();
  }

  public final boolean getEverBrownOut() {
    return this.everBrownout;
  }
}
