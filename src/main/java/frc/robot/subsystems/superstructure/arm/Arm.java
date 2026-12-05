package frc.robot.subsystems.superstructure.arm;

import static edu.wpi.first.units.Units.*;

import edu.wpi.first.math.MathUtil;
import edu.wpi.first.math.controller.ArmFeedforward;
import edu.wpi.first.math.controller.PIDController;
import edu.wpi.first.wpilibj.DutyCycleEncoder;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.subsystems.superstructure.arm.ArmConstants.*;

public class Arm extends SubsystemBase{
    private final ArmIO armIO;

    public Arm(ArmIO armIO) {
        this.armIO = armIO;
    }

    public double getRadians() {
        return encoder.get() * 2.0 * Math.PI;
    }

    public void setTargetAngle(double radians) {
       targetRadians = MathUtil.clamp(radians, minRadians, maxRadians); // three errors here with target radians minradians and maxradians
    }

    public Command moveToAngleCommand(double radians) {
        return runOnce(() -> setTargetAngle(radians));
    }

    public void stopMotors() {
        armIO.stopMotor();
    }

    @Override
    public void periodic() {
    }
}
