package frc.robot.testing2026;

import edu.wpi.first.math.geometry.Translation2d;
import frc.robot.testing2026.FieldConstants.LinesHorizontal;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public enum Goal {
  HUB(FieldConstants.hubCenter),
  LEFT(new Translation2d(1.5, (2 * LinesHorizontal.center) - 1.5)),
  RIGHT(new Translation2d(1.5, 1.5)),
  CENTER(new Translation2d(1.5, LinesHorizontal.center));

  public final Translation2d pose;
}
