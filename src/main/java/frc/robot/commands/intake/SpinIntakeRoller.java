package frc.robot.commands.intake;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.intake.IntakeConstants;
import frc.robot.subsystems.intake.IntakeRoller;

public class SpinIntakeRoller extends Command {

    private IntakeRoller intakeRoller;

    public SpinIntakeRoller(IntakeRoller roller) {
        addRequirements(roller);
        this.intakeRoller = roller;
    }

    @Override
    public void execute() {
        intakeRoller.set(IntakeConstants.ROLLER_SPEED);
    }
}
