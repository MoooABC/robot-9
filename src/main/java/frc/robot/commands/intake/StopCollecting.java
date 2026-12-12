package frc.robot.commands.intake;

import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;
import frc.robot.subsystems.intake.IntakeArm;
import frc.robot.subsystems.intake.IntakeRoller;

public class StopCollecting extends SequentialCommandGroup {

    public StopCollecting() {
        super(new IntakeArmUp(IntakeArm.getInstance(), true)
                .alongWith(new StopIntakeRoller(IntakeRoller.getInstance()))
        );
    }
}