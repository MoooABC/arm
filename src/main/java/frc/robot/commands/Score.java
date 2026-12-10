package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;
import frc.robot.Levels;
import frc.robot.commands.griper.OpenGriper;
import frc.robot.commands.joint.SetJointAngle;
import frc.robot.subsystems.Griper;
import frc.robot.subsystems.Joint;

public class Score extends SequentialCommandGroup {
    private double targetAngle;

    public Score(Levels level) {
        super(new SetJointAngle(Joint.getInstance(), () -> level.getAngle()),
                new OpenGriper(Griper.getInstance())
        );
    }
}
