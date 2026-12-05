package frc.robot.subsystems.superstructure.arm;

import edu.wpi.first.math.controller.ArmFeedforward;
import edu.wpi.first.math.controller.PIDController;
import edu.wpi.first.wpilibj.DutyCycleEncoder;

public class ArmConstants {
    public static final int ARM_LEFT_MOTOR_ID = 15;
    public static final int ARM_RIGHT_MOTOR_ID = 19;

    public static final int ARM_CURRENT_LIMIT = 10;

    public final DutyCycleEncoder encoder = new DutyCycleEncoder(0);
    public final PIDController pid = new PIDController (1.5, 0.0, 0.1);
    public final ArmFeedforward feedforward = new ArmFeedforward(0.0, 0.4, 0.0); // check these values, relocate if needed

    public double targetRadians = 0.0;
    public final double minRadians = Math.toRadians(0);
    public final double maxRadians = Math.toRadians(0.65);
}
