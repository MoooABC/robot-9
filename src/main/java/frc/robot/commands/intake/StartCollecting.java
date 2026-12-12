package frc.robot.commands.intake;

import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;
import frc.robot.subsystems.intake.IntakeArm;
import frc.robot.subsystems.intake.IntakeRoller;

public class StartCollecting extends SequentialCommandGroup {

    public StartCollecting() {
        super(new IntakeArmDown(IntakeArm.getInstance(), true)
                .alongWith(new SpinIntakeRoller(IntakeRoller.getInstance()))
        );
    }
}