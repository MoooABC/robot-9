package frc.robot.subsystems.arm;

import com.ctre.phoenix6.configs.CurrentLimitsConfigs;
import com.spikes2212.util.smartmotorcontrollers.TalonFXWrapper;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.RobotMap;

public class Gripper extends SubsystemBase {
    private final TalonFXWrapper motor;

    private static Gripper instance;

    public static Gripper getInstance() {
        if (Gripper.instance == null) {
            Gripper.instance = new Gripper(new TalonFXWrapper(RobotMap.CAN.GRIPPER_ID));
        }
        return Gripper.instance;
    }

    private Gripper(TalonFXWrapper motor) {
        this.motor = motor;

        motor.setInverted(ArmConstants.IS_GRIPPER_MOTOR_INVERTED);
        motor.getConfigurator().apply(new CurrentLimitsConfigs()
                .withStatorCurrentLimit(ArmConstants.GRIPPER_CURRENT_LIMIT)
                .withStatorCurrentLimitEnable(true)
        );
    }

    public void stop() {
        motor.stopMotor();
    }

    public void set(double speed) {
        motor.set(speed);
    }

    public double getCurrent() {
        return motor.getCurrent();
    }
}
