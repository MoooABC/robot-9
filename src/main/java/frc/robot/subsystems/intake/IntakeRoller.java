package frc.robot.subsystems.intake;

import com.spikes2212.util.smartmotorcontrollers.SmartMotorController;
import com.spikes2212.util.smartmotorcontrollers.TalonFXWrapper;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.RobotMap;

public class IntakeRoller extends SubsystemBase {

    private final SmartMotorController motor;
    private final double speed;

    private static IntakeRoller instance;

    public IntakeRoller getInstance() {
        if (IntakeRoller.instance == null) {
            IntakeRoller.instance = new IntakeRoller(1.0, new TalonFXWrapper(RobotMap.CAN.INTAKE_ROLLER_MOTOR_ID));
        }

        return IntakeRoller.instance;
    }

    private IntakeRoller(double speed, SmartMotorController motor) {
        this.speed = speed;
        this.motor = motor;
    }

    public void spin() {
        motor.set(speed);
    }

    public void stop() {
        motor.stopMotor();
    }
}
