package frc.robot.commands.intake;

import com.spikes2212.command.genericsubsystem.commands.smartmotorcontrollergenericsubsystem.MoveSmartMotorControllerGenericSubsystem;
import com.spikes2212.control.FeedForwardController;
import com.spikes2212.control.FeedForwardSettings;
import com.spikes2212.control.PIDSettings;
import com.spikes2212.util.UnifiedControlMode;
import frc.robot.subsystems.intake.IntakeArm;
import frc.robot.subsystems.intake.IntakeConstanst;

public class IntakeArmDown extends MoveSmartMotorControllerGenericSubsystem {

    private final boolean stopWhenReachingTarget;

    public IntakeArmDown(IntakeArm intakeArm, boolean stopWhenReachingTarget) {
        super(intakeArm,
                new PIDSettings(0, 0, 0, 0, 0,0),
                new FeedForwardSettings(0, 0, 0, 00, FeedForwardController.ControlMode.ANGULAR_POSITION),
                UnifiedControlMode.POSITION,
                () -> IntakeConstanst.CLOSE_ARM_ANGLE,
                true // fot tuning
        );
        this.stopWhenReachingTarget = stopWhenReachingTarget;
    }

    @Override
    public void end(boolean interrupted) {
        if(stopWhenReachingTarget) super.end(interrupted);
    }
}
