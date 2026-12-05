package frc.robot.subsystems.superstructure.arm;

import static edu.wpi.first.units.Units.Amps;
import static edu.wpi.first.units.Units.RotationsPerSecond;
import static edu.wpi.first.units.Units.Volts;
import edu.wpi.first.units.measure.MutAngularVelocity;
import edu.wpi.first.units.measure.MutCurrent;
import edu.wpi.first.units.measure.MutVoltage;
import edu.wpi.first.units.measure.Voltage;
import frc.robot.subsystems.superstructure.arm.ArmConstants;
import frc.robot.subsystems.superstructure.arm.ArmIO.ArmIOInputs;
import frc.robot.util.SparkUtil;

import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.ClosedLoopConfig;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;

public class ArmIOReal implements ArmIO{
    
    public MutVoltage armAppliedVoltage = Volts.mutable(0);
    public MutCurrent armCurrentDraw = Amps.mutable(0);
    public MutAngularVelocity armVelocity = RotationsPerSecond.mutable(0);

    public ArmIOReal() {
        armLeftMotor = new SparkMax(ArmConstants.ARM_LEFT_MOTOR_ID, MotorType.kBrushless);

        armLeftMotorConfig = new SparkMaxConfig();
        armLeftMotorConfig.smartCurrentLimit(ArmConstants.ARM_CURRENT_LIMIT);
        //armLeftMotorConfig.inverted(false);
        armLeftMotorConfig.idleMode(IdleMode.kCoast);
        SparkUtil.tryUntilOk(armLeftMotor, 5,
                () -> armLeftMotor.configure(armLeftMotorConfig, ResetMode.kResetSafeParameters,
                        PersistMode.kPersistParameters));

        armRightMotor = new SparkMax(ArmConstants.ARM_RIGHT_MOTOR_ID, MotorType.kBrushless);

        armRightMotorConfig = new SparkMaxConfig();
        armRightMotorConfig.smartCurrentLimit(ArmConstants.ARM_CURRENT_LIMIT);
        //armRightMotorConfig.inverted(false);
        armRightMotorConfig.idleMode(IdleMode.kCoast);
        SparkUtil.tryUntilOk(armRightMotor, 5,
                () -> armRightMotor.configure(armRightMotorConfig, ResetMode.kResetSafeParameters,
                        PersistMode.kPersistParameters));
    }

    private SparkMax armLeftMotor;
    private SparkMaxConfig armLeftMotorConfig;
    private SparkMax armRightMotor;
    private SparkMaxConfig armRightMotorConfig;

    @Override
    public void setMotorVoltage(Voltage voltage) {
        armLeftMotor.setVoltage(voltage);
        armRightMotor.setVoltage(voltage);
    }

    @Override
    public void stopMotor() {
        armLeftMotor.stopMotor();
        armRightMotor.stopMotor();
    }

    @Override
    public void setPID(double kP, double kI, double kD) {
        ClosedLoopConfig config = new ClosedLoopConfig();
        config.p(kP);
        config.i(kI);
        config.d(kD);
        armLeftMotorConfig.apply(config);
        SparkUtil.tryUntilOk(armLeftMotor, 5, () -> armLeftMotor.configure(armLeftMotorConfig, ResetMode.kResetSafeParameters,
                PersistMode.kPersistParameters));
        armRightMotorConfig.apply(config);
        SparkUtil.tryUntilOk(armRightMotor, 5, () -> armRightMotor.configure(armRightMotorConfig, ResetMode.kResetSafeParameters,
                PersistMode.kPersistParameters));
    }
}
