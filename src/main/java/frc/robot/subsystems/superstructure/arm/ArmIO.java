package frc.robot.subsystems.superstructure.arm;

import static edu.wpi.first.units.Units.Amps;
import static edu.wpi.first.units.Units.RotationsPerSecond;
import static edu.wpi.first.units.Units.Volts;
import static edu.wpi.first.units.Units.Radians;

import org.littletonrobotics.junction.AutoLog;

import edu.wpi.first.units.measure.MutAngularVelocity;
import edu.wpi.first.units.measure.MutAngle;
import edu.wpi.first.units.measure.MutCurrent;
import edu.wpi.first.units.measure.MutVoltage;
import edu.wpi.first.units.measure.Voltage;

public interface ArmIO {

    @AutoLog
    public static class ArmIOInputs {
        public MutVoltage armAppliedVoltageLeft = Volts.mutable(0);
        public MutVoltage armAppliedVoltageRight = Volts.mutable(0);
        public MutVoltage armAppliedVoltageAvg = Volts.mutable(0);
        public MutCurrent armCurrentDrawLeft = Amps.mutable(0);
        public MutCurrent armCurrentDrawRight = Amps.mutable(0);
        public MutCurrent armCurrentDrawAvg = Amps.mutable(0);
        public MutAngularVelocity armVelocityAvg = RotationsPerSecond.mutable(0);
        public MutAngle armTargetRadians = Radians.mutable(0);
        public MutAngle armCurrentRadians = Radians.mutable(0);
    }

    default void updateInputs(ArmIOInputs inputs) {
    }

    default void stopMotor() {
    }

    default void setMotorVoltage(Voltage voltage) {
    }

    default void setTargetAngle(double radians) {
    }

    default void setPID(double kP, double kI, double kD) { 
    }
}
