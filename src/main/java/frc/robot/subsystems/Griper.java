package frc.robot.subsystems;

import com.ctre.phoenix6.configs.CurrentLimitsConfigs;
import com.spikes2212.util.smartmotorcontrollers.TalonFXWrapper;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.GriperConstants;
import frc.robot.RobotMap;

public class Griper extends SubsystemBase {
    private final TalonFXWrapper motor;

    private static Griper instance;

    public static Griper getInstance() {
        if (Griper.instance == null) {
            Griper.instance = new Griper(new TalonFXWrapper(RobotMap.CAN.GRIPER_ID));
        }
        return Griper.instance;
    }

    private Griper(TalonFXWrapper motor) {
        this.motor = motor;

        motor.setInverted(GriperConstants.IS_MOTOR_INVERTED);
        motor.getConfigurator().apply(new CurrentLimitsConfigs()
                .withStatorCurrentLimit(GriperConstants.CURRENT_LIMIT)
                .withStatorCurrentLimitEnable(true)
        );
    }

    public void stop() {
        motor.stopMotor();
    }

    public void set(double speed) {
        motor.set(speed);
    }

    public double getCurrent() {
        return motor.getCurrent();
    }
}
