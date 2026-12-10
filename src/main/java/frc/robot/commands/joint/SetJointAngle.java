package frc.robot.commands.joint;


import com.spikes2212.command.genericsubsystem.commands.smartmotorcontrollergenericsubsystem.MoveSmartMotorControllerGenericSubsystem;
import com.spikes2212.util.UnifiedControlMode;
import frc.robot.ArmConstants;
import frc.robot.subsystems.Joint;

import java.util.function.Supplier;

public class SetJointAngle extends MoveSmartMotorControllerGenericSubsystem {

    public SetJointAngle(Joint joint, Supplier<Double> angle) {
        super(joint, ArmConstants.JOINT_PID, ArmConstants.JOINT_FF, UnifiedControlMode.POSITION, angle, ArmConstants.UPDATE_PERIODICALLY);
    }
}
