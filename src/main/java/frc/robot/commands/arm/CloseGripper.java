package frc.robot.commands.arm;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.arm.ArmConstants;
import frc.robot.subsystems.arm.Gripper;

public class CloseGripper extends Command {

    private final Gripper gripper;

    public CloseGripper(Gripper gripper) {
        addRequirements(gripper);
        this.gripper = gripper;
    }

    @Override
    public void execute() {
        gripper.set(-ArmConstants.GRIPPER_SPEED);
    }

    @Override
    public boolean isFinished() {
        return gripper.getCurrent() >= ArmConstants.MIN_CURRENT_TO_STOP_CLOSE;
    }

    @Override
    public void end(boolean interrupted) {
        gripper.stop();
    }
}