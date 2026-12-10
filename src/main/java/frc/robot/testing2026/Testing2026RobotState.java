package frc.robot.testing2026;

import edu.wpi.first.math.geometry.Rectangle2d;
import edu.wpi.first.math.geometry.Translation2d;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import frc.robot.generic.RobotState;
import frc.robot.testing2026.FieldConstants.LinesHorizontal;
import frc.robot.testing2026.FieldConstants.LinesVertical;
import lombok.Getter;
import lombok.Setter;
import org.littletonrobotics.junction.AutoLogOutput;
import org.littletonrobotics.junction.AutoLogOutputManager;

public class Testing2026RobotState {
  private static Testing2026RobotState instance;

  public static Testing2026RobotState getInstance() {
    if (instance == null) {
      instance = new Testing2026RobotState();
    }
    return instance;
  }

  private Testing2026RobotState() {
    AutoLogOutputManager.addObject(this);
  }

  @Getter @Setter private boolean autoGoal = true;
  @AutoLogOutput @Getter @Setter private Goal goal;

  private static final Rectangle2d topTarget =
      new Rectangle2d(
          new Translation2d(LinesVertical.starting, LinesHorizontal.leftTrenchOpenStart),
          new Translation2d(FieldConstants.fieldWidth * 2, LinesHorizontal.center));
  private static final Rectangle2d bottomTarget =
      new Rectangle2d(
          new Translation2d(LinesVertical.starting, LinesHorizontal.rightTrenchOpenEnd),
          new Translation2d(FieldConstants.fieldWidth * 2, LinesHorizontal.center));

  public Goal updateGoal() {
    if (!autoGoal) {
      return goal;
    }
    Translation2d position = RobotState.getInstance().getRobotPosition().getTranslation();
    if (topTarget.contains(position)) {
      goal = Goal.RIGHT;
    } else if (bottomTarget.contains(position)) {
      goal = Goal.LEFT;
    } else {
      goal = Goal.HUB;
    }
    return goal;
  }

  public Command setGoalCommand(Goal goal) {
    return Commands.runOnce(() -> this.goal = goal);
  }
}
