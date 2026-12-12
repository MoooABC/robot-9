package frc.robot.subsystems.intake;

import com.spikes2212.command.genericsubsystem.smartmotorcontrollersubsystem.SmartMotorControllerGenericSubsystem;
import com.spikes2212.util.smartmotorcontrollers.SmartMotorController;
import com.spikes2212.util.smartmotorcontrollers.TalonFXWrapper;
import edu.wpi.first.wpilibj.DutyCycleEncoder;
import frc.robot.RobotMap;


public class IntakeArm extends SmartMotorControllerGenericSubsystem {

    private static IntakeArm instance;

    private final DutyCycleEncoder throughBore;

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

        this.throughBore = new DutyCycleEncoder(RobotMap.DIO.THROUGH_BORE_ID);

        namespace.putNumber("intake arm angle", throughBore.get());
        /*
            I do not know if .get() returns the angle. in WPILib docs it said that it returns "the current count".
            what count? well. the current one.

            now I saw that the sensor just count shaft rotation. and that it is always integer. so it probably returns that count

            oh. i used Encoder instead of DutyCycleEncoder.
        */
    }
}
