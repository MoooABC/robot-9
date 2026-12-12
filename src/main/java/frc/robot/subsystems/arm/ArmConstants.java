package frc.robot.subsystems.arm;

public interface ArmConstants {
    double CURRENT_LIMIT = 60.0;
    double CONVERT_RATIO =  5.0;

    double GRIPER_CURRENT_LIMIT = -1.0;
    boolean IS_GRIPER_MOTOR_INVERTED = false;

    double MIN_CURRENT_TO_STOP_OPEN = -1.0;
    double GRIPER_SPEED = 1;
    double MIN_CURRENT_TO_STOP_CLOSE = -1.0;
}
