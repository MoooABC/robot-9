package frc.robot.commands.intake;

import edu.wpi.first.wpilibj2.command.InstantCommand;
import frc.robot.subsystems.intake.IntakeRoller;

public class StopIntakeRoller extends InstantCommand {

    public StopIntakeRoller(IntakeRoller roller) {
        super(roller::stop);
    }
}