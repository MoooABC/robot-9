package frc.robot.commands.arm;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.arm.ArmConstants;
import frc.robot.subsystems.arm.Griper;

public class CloseGriper extends Command {

    private Griper griper;

    public CloseGriper(Griper griper) {
        this.griper = griper;
    }

    @Override
    public void execute() {
        griper.set(-ArmConstants.GRIPER_SPEED);
    }

    @Override
    public boolean isFinished() {
        return griper.getCurrent() >= ArmConstants.MIN_CURRENT_TO_STOP_CLOSE;
    }

    @Override
    public void end(boolean interrupted) {
        griper.stop();
    }
}