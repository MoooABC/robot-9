package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;
import frc.robot.commands.arm.CloseGripper;
import frc.robot.commands.arm.SetJointAngle;
import frc.robot.commands.intake.StopCollecting;
import frc.robot.subsystems.arm.Gripper;
import frc.robot.subsystems.arm.Joint;


public class Transform extends SequentialCommandGroup {

    public Transform() {
        super(new StopCollecting(),
                new SetJointAngle(Joint.getInstance(), () -> -1.0), // TODO: put the real angle
                new CloseGripper(Gripper.getInstance())
        );
    }
}
