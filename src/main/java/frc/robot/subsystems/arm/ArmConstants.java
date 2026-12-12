package frc.robot.subsystems.arm;

import com.spikes2212.control.FeedForwardController;
import com.spikes2212.control.FeedForwardSettings;
import com.spikes2212.control.PIDSettings;

public interface ArmConstants {
    double CURRENT_LIMIT = 60.0;
    double CONVERT_RATIO =  5.0;

    PIDSettings JOINT_PID = new PIDSettings(0, 0, 0, 0, 0, 0);
    FeedForwardSettings JOINT_FF = new FeedForwardSettings(0, 0, 0, 0, FeedForwardController.ControlMode.ANGULAR_POSITION);
    boolean UPDATE_PERIODICALLY = true;


    double GRIPPER_CURRENT_LIMIT = -1.0;
    boolean IS_GRIPPER_MOTOR_INVERTED = false;

    double MIN_CURRENT_TO_STOP_OPEN = -1.0;
    double GRIPPER_SPEED = 1;
    double MIN_CURRENT_TO_STOP_CLOSE = -1.0;
}
