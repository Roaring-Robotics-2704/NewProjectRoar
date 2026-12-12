package frc.robot;

import static edu.wpi.first.units.Units.Volts;

import frc.robot.subsystems.superstructure.arm.ArmConstants.*;

import edu.wpi.first.math.MathUtil;
import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.math.kinematics.ChassisSpeeds;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import frc.robot.subsystems.drive.Drive;
import frc.robot.subsystems.drive.GyroIO;
import frc.robot.subsystems.drive.GyroIONavX;
import frc.robot.subsystems.drive.ModuleIO;
import frc.robot.subsystems.drive.ModuleIOSpark;
import frc.robot.subsystems.superstructure.arm.Arm;
import frc.robot.subsystems.superstructure.arm.ArmConstants;
import frc.robot.subsystems.superstructure.arm.ArmIOReal;
import frc.robot.subsystems.superstructure.arm.ArmIOSim;
import frc.robot.subsystems.superstructure.indexer.Indexer;
import frc.robot.subsystems.superstructure.indexer.IndexerIOReal;
import frc.robot.subsystems.superstructure.indexer.IndexerIOSim;
import frc.robot.subsystems.superstructure.intake.Intake;
import frc.robot.subsystems.superstructure.intake.IntakeIOReal;
import frc.robot.subsystems.superstructure.intake.IntakeIOSim;
import frc.robot.subsystems.superstructure.turret.Turret;
import frc.robot.subsystems.superstructure.turret.TurretIOReal;
import frc.robot.subsystems.superstructure.turret.TurretIOSim;

public class RobotContainer {
    private static final double controllerDeadband = 0.08;

    private final Drive drive;
    private final Turret turret;
    private final Indexer indexer;
    private final Intake intake;
    private final Arm arm;
    private final CommandXboxController controller = new CommandXboxController(0);

    public RobotContainer() {
        drive = switch (Constants.currentMode) {
            case REAL -> new Drive(
                    new GyroIONavX(),
                    new ModuleIOSpark(0),
                    new ModuleIOSpark(1),
                    new ModuleIOSpark(2),
                    new ModuleIOSpark(3),
                    pose -> {
                    });
            case SIM, REPLAY -> new Drive(
                    new GyroIO() {
                    },
                    new ModuleIO() {
                    },
                    new ModuleIO() {
                    },
                    new ModuleIO() {
                    },
                    new ModuleIO() {
                    },
                    pose -> {
                    });
        };

        turret = switch (Constants.currentMode) {
            case REAL -> new Turret(
                    new TurretIOReal());
            case SIM, REPLAY -> new Turret(
                    new TurretIOSim());
        };

        indexer = switch (Constants.currentMode) {
            case REAL -> new Indexer(
                    new IndexerIOReal());
            case SIM, REPLAY -> new Indexer(
                    new IndexerIOSim());
        };

        intake = switch (Constants.currentMode) {
            case REAL -> new Intake(
                    new IntakeIOReal());
            case SIM, REPLAY -> new Intake(
                    new IntakeIOSim());
        };

        arm = switch (Constants.currentMode) {
            case REAL -> new Arm(
                    new ArmIOReal());
            case SIM, REPLAY -> new Arm(
                    new ArmIOSim());
        };

        configureButtonBindings();
    }

    private void configureButtonBindings() {
        drive.setDefaultCommand(Commands.run(
                () -> {
                    double xSpeed = -MathUtil.applyDeadband(controller.getLeftY(), controllerDeadband)
                            * drive.getMaxLinearSpeedMetersPerSec();
                    double ySpeed = -MathUtil.applyDeadband(controller.getLeftX(), controllerDeadband)
                            * drive.getMaxLinearSpeedMetersPerSec();
                    double rotSpeed = -MathUtil.applyDeadband(controller.getRightX(), controllerDeadband)
                            * drive.getMaxAngularSpeedRadPerSec();

                    drive.runVelocity(ChassisSpeeds.fromFieldRelativeSpeeds(
                            xSpeed,
                            ySpeed,
                            rotSpeed,
                            drive.getRotation()));
                },
                drive));

        controller.x().onTrue(Commands.runOnce(drive::stopWithX, drive));

        controller.start().onTrue(Commands.runOnce(
                () -> drive.resetOdometry(new Pose2d(drive.getPose().getTranslation(), new Rotation2d())),
                drive)
                .ignoringDisable(true));

        //controller.rightTrigger().onTrue()
        
        controller.a().onTrue(arm.moveToAngleCommand(ArmConstants.maxRadians));
        controller.b().onTrue(arm.moveToAngleCommand(ArmConstants.minRadians));
    }

    public Command getAutonomousCommand() {
        return Commands.none();
    }

    public void resetSimulationField() {
    }

    public void updateSimulation() {
    }
}