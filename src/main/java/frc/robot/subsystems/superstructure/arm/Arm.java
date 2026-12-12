package frc.robot.subsystems.superstructure.arm;

import org.littletonrobotics.junction.Logger;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Arm extends SubsystemBase{
    private final ArmIO armIO;
    private final ArmIOInputsAutoLogged inputs = new ArmIOInputsAutoLogged();

    public Arm(ArmIO armIO) {
        this.armIO = armIO;
    }

    public double getRadians() {
        return ArmConstants.encoder.get() * 2.0 * Math.PI;
    }

    public void setTargetAngle(double radians) {
        armIO.setTargetAngle(radians);
    }

    public Command moveToAngleCommand(double radians) {
        return runOnce(() -> setTargetAngle(radians));
    }

    public void stopMotors() {
        armIO.stopMotor();
    }

    @Override
    public void periodic() {
        armIO.updateInputs(inputs);
        Logger.processInputs("Arm", inputs);
    }
}
