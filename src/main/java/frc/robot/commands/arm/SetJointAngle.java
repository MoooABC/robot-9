package frc.robot.commands.arm;


import com.spikes2212.command.genericsubsystem.commands.smartmotorcontrollergenericsubsystem.MoveSmartMotorControllerGenericSubsystem;
import com.spikes2212.control.FeedForwardController;
import com.spikes2212.control.FeedForwardSettings;
import com.spikes2212.control.PIDSettings;
import com.spikes2212.util.UnifiedControlMode;
import frc.robot.subsystems.arm.Joint;
import frc.robot.subsystems.intake.IntakeConstants;

import java.util.function.Supplier;

public class SetJointAngle extends MoveSmartMotorControllerGenericSubsystem {

    public SetJointAngle(Joint joint, Supplier<Double> angle) {
        super(joint,
                new PIDSettings(0, 0, 0, 0, 0, 0),
                new FeedForwardSettings(0, 0, 0, 0, FeedForwardController.ControlMode.ANGULAR_POSITION),
                UnifiedControlMode.POSITION,
                angle,
                IntakeConstants.UPDATE_PERIODICALLY
        );
    }
}