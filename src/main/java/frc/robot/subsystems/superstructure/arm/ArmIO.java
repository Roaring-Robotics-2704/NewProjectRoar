package frc.robot.subsystems.superstructure.arm;

import static edu.wpi.first.units.Units.Amps;
import static edu.wpi.first.units.Units.RotationsPerSecond;
import static edu.wpi.first.units.Units.Volts;
import edu.wpi.first.units.measure.MutAngularVelocity;
import edu.wpi.first.units.measure.MutCurrent;
import edu.wpi.first.units.measure.MutVoltage;
import edu.wpi.first.units.measure.Voltage;
import frc.robot.subsystems.superstructure.intake.IntakeIO.IntakeIOInputs;

public interface ArmIO {

    public static class ArmIOInputs {
        public MutVoltage armAppliedVoltage = Volts.mutable(0);
        public MutCurrent armCurrentDraw = Amps.mutable(0);
        public MutAngularVelocity armVelocity = RotationsPerSecond.mutable(0);
    }

    default void updateInputs(IntakeIOInputs inputs) {
    }

    default void stopMotor() {
    }

    default void setMotorVoltage(Voltage voltage) {
    }

    default void setPID(double kP, double kI, double kD) { 
    }
}
