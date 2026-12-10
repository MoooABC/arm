package frc.robot.subsystems;

import com.ctre.phoenix6.configs.CurrentLimitsConfigs;
import com.ctre.phoenix6.hardware.CANcoder;
import com.spikes2212.command.genericsubsystem.smartmotorcontrollersubsystem.SmartMotorControllerGenericSubsystem;
import com.spikes2212.dashboard.RootNamespace;
import com.spikes2212.util.smartmotorcontrollers.TalonFXWrapper;
import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.units.AngleUnit;
import edu.wpi.first.units.Unit;
import edu.wpi.first.units.Units;
import edu.wpi.first.units.measure.Angle;
import frc.robot.ArmConstants;
import frc.robot.RobotMap;

public class Joint extends SmartMotorControllerGenericSubsystem {

    private final TalonFXWrapper motor;
    private static Joint instance;
    private final RootNamespace namespace;
    private final CANcoder canCoder;

    public static Joint getInstance() {
        if (Joint.instance == null) {
            Joint.instance = new Joint(
                    new TalonFXWrapper(RobotMap.CAN.JOINT_ID),
                    "joint",
                    new CANcoder(RobotMap.CAN.JOINT_CAN_CODER_ID)
            );
        }
        return Joint.instance;
    }

    private Joint(TalonFXWrapper motor, String namespaceName, CANcoder canCoder) {
        super("joint", motor);
        this.motor = motor;
        this.namespace = new RootNamespace(namespaceName);
        this.canCoder = canCoder;

        configureDashboard();
        configureMotor();
    }

    private void configureMotor() {
        motor.restoreFactoryDefaults();
        motor.getConfigurator().apply(new CurrentLimitsConfigs()
                .withStatorCurrentLimit(ArmConstants.CURRENT_LIMIT)
                .withStatorCurrentLimitEnable(true)
        );
        motor.setEncoderConversionFactor(ArmConstants.CONVERT_RATIO);
    }

    public Angle getAngle() {
        return canCoder.getAbsolutePosition().getValue();
    }

    @Override
    public void configureDashboard() {
        namespace.putNumber("angle", () -> getAngle().in(Units.Degrees));
    }
}
