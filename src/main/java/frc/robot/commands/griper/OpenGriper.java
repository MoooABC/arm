package frc.robot.commands.griper;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.GriperConstants;
import frc.robot.subsystems.Griper;

public class OpenGriper extends Command {

    private Griper griper;

    public OpenGriper(Griper griper) {
        this.griper = griper;
    }

    @Override
    public void execute() {
        griper.set(GriperConstants.MOTOR_SPEED);
    }

    @Override
    public boolean isFinished() {
        return griper.getCurrent() >= GriperConstants.MIN_CURRENT_TO_STOP_OPEN;
    }

    @Override
    public void end(boolean interrupted) {
        griper.stop();
    }
}