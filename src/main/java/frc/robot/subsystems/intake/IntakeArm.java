package frc.robot.subsystems.intake;

import com.spikes2212.command.genericsubsystem.smartmotorcontrollersubsystem.SmartMotorControllerGenericSubsystem;
import com.spikes2212.util.smartmotorcontrollers.SmartMotorController;
import com.spikes2212.util.smartmotorcontrollers.TalonFXWrapper;
import frc.robot.RobotMap;

public class IntakeArm extends SmartMotorControllerGenericSubsystem {

    private static IntakeArm instance;

    public static IntakeArm getInstance() {
        if (IntakeArm.instance == null) {
            IntakeArm.instance = new IntakeArm(
                    new TalonFXWrapper(RobotMap.CAN.INTAKE_ARM_MOTOR_1_ID),
                    new TalonFXWrapper(RobotMap.CAN.INTAKE_ARM_MOTOR_2_ID));
        }

        return IntakeArm.instance;
    }

    private IntakeArm(SmartMotorController motor1, SmartMotorController motor2) {
        super("intake arm", motor1, motor2);
        motor2.setInverted(true);
    }
}
