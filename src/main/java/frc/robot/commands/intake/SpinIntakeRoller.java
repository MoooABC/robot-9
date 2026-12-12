package frc.robot.commands.intake;

import edu.wpi.first.wpilibj2.command.InstantCommand;
import frc.robot.subsystems.intake.IntakeRoller;

public class SpinIntakeRoller extends InstantCommand {

    public SpinIntakeRoller(IntakeRoller roller) {
        super(new Runnable() {
            @Override
            public void run() {
                roller.spin();
            }
        });
    }
}
