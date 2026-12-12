package frc.robot.subsystems.intake;

import com.spikes2212.command.genericsubsystem.MotoredGenericSubsystem;
import com.spikes2212.util.smartmotorcontrollers.SmartMotorController;
import com.spikes2212.util.smartmotorcontrollers.TalonFXWrapper;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.RobotMap;

public class IntakeRoller extends MotoredGenericSubsystem {

    private final SmartMotorController motor;

    private static IntakeRoller instance;

    public static IntakeRoller getInstance() {
        if (IntakeRoller.instance == null) {
            IntakeRoller.instance = new IntakeRoller(1.0, new TalonFXWrapper(RobotMap.CAN.INTAKE_ROLLER_MOTOR_ID));
        }

        return IntakeRoller.instance;
    }

    private IntakeRoller(double speed, SmartMotorController motor) {
        super("intake roller", motor);
        this.motor = motor;
    }

    public void set(double speed) {
        super.apply(speed);
    }
}
