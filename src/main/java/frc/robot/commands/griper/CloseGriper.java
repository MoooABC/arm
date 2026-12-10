package frc.robot.commands.griper;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.GriperConstants;
import frc.robot.subsystems.Griper;

public class CloseGriper extends Command {

    private Griper griper;

    public CloseGriper(Griper griper) {
        this.griper = griper;
    }

    @Override
    public void execute() {
        griper.set(-GriperConstants.MOTOR_SPEED);
    }

    @Override
    public boolean isFinished() {
        return griper.getCurrent() >= GriperConstants.MIN_CURRENT_TO_STOP_CLOSE;
    }

    @Override
    public void end(boolean interrupted) {
        griper.stop();
    }
}