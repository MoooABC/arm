package frc.robot;

import com.spikes2212.control.FeedForwardController;
import com.spikes2212.control.FeedForwardSettings;
import com.spikes2212.control.PIDSettings;
import com.spikes2212.dashboard.RootNamespace;

public interface ArmConstants {
    RootNamespace NAMESPACE = new RootNamespace("arm constants");
    PIDSettings JOINT_PID = NAMESPACE.addPIDNamespace("joint pid",
            new PIDSettings(0, 0, 0, 0, 0, 0));
    FeedForwardSettings JOINT_FF = NAMESPACE.addFeedForwardNamespace("joint feed forward",
            new FeedForwardSettings(0, 0, 0, 0, FeedForwardController.ControlMode.ANGULAR_POSITION));
    double CURRENT_LIMIT = 60.0;
    double CONVERT_RATIO = 5.0;
    boolean UPDATE_PERIODICALLY = true;
}
