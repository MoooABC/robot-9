package frc.robot.commands.intake;

import com.spikes2212.command.genericsubsystem.commands.smartmotorcontrollergenericsubsystem.MoveSmartMotorControllerGenericSubsystem;
import com.spikes2212.util.UnifiedControlMode;
import frc.robot.subsystems.arm.ArmConstants;
import frc.robot.subsystems.intake.IntakeArm;
import frc.robot.subsystems.intake.IntakeConstants;

public class IntakeArmDown extends MoveSmartMotorControllerGenericSubsystem {

    private final boolean stopWhenReachingTarget;

    public IntakeArmDown(IntakeArm intakeArm, boolean stopWhenReachingTarget) {
        super(intakeArm,
                ArmConstants.JOINT_PID,
                ArmConstants.JOINT_FF,
                UnifiedControlMode.POSITION,
                () -> IntakeConstants.CLOSE_ARM_ANGLE,
                ArmConstants.UPDATE_PERIODICALLY
        );
        this.stopWhenReachingTarget = stopWhenReachingTarget;
    }

    @Override
    public void end(boolean interrupted) {
        if(stopWhenReachingTarget) super.end(interrupted);
    }
}
