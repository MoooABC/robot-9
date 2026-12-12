package frc.robot.commands.arm;

import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;
import frc.robot.Levels;
import frc.robot.subsystems.arm.Gripper;
import frc.robot.subsystems.arm.Joint;

public class Score extends SequentialCommandGroup {

    public Score(Joint joint, Gripper gripper, Levels level) {
        super(new SetJointAngle(Joint.getInstance(), level::getAngle),
                new OpenGripper(Gripper.getInstance())
        );
    }
}
