package frc.robot.subsystems;

import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.spark.config.SparkMaxConfig;
import edu.wpi.first.wpilibj.drive.DifferentialDrive;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;

public class Drivetrain extends SubsystemBase {
    // we should also declare/initiate the gyro here to set up our robot odometry
    private SparkMax leftFront;
    private SparkMax rightFront;
    private SparkMax leftBack;
    private SparkMax rightBack;

    private SparkMaxConfig config = new SparkMaxConfig();

    private DifferentialDrive diffDrive;
    private double speed;
    private double rotation;
    private boolean quickTurn;

    public Drivetrain() {
        leftFront = new SparkMax(Constants.DRIVE_LEFT_FRONT_ID, MotorType.kBrushless);
        rightFront = new SparkMax(Constants.DRIVE_RIGHT_FRONT_ID, MotorType.kBrushless);
        leftBack = new SparkMax(Constants.DRIVE_LEFT_BACK_ID, MotorType.kBrushless);
        rightBack = new SparkMax(Constants.DRIVE_RIGHT_BACK_ID, MotorType.kBrushless);
        SparkMax[] motors = new SparkMax[]{leftFront, rightFront, leftBack, rightBack};

<<<<<<< Updated upstream
        for (CANSparkMax motor : motors) {
            initMotor(motor);
        }
=======
        boolean rightInvert = false;
        boolean leftInvert = true;
>>>>>>> Stashed changes

        config = new SparkMaxConfig();
        config
            .idleMode(IdleMode.kCoast)
            .smartCurrentLimit(60)
            .voltageCompensation(12)
            .inverted(leftInvert);
        config.signals.appliedOutputPeriodMs(20);

        leftFront.configure(config, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);

        config.inverted(rightInvert);
        rightFront.configure(config, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);

        config.inverted(leftInvert);
        config.follow(Constants.DRIVE_LEFT_FRONT_ID);
        leftBack.configure(config, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);

        config.inverted(rightInvert);
        config.follow(Constants.DRIVE_RIGHT_FRONT_ID);
        rightBack.configure(config, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);

        diffDrive = new DifferentialDrive(this.leftFront, this.rightFront);
        // this line down here sets up the robot odometry; the DifferentialDriveOdometry
        // takes three arguments: rotation(rotation2d, left encoder reading and right
        // encoder reading
        // odometry = new DifferentialDriveOdometry(this.getRotation2d,
        // this.leftFrontEncoder.getPosition(), this.rightFrontEncoder.getPositiobn());
    }

<<<<<<< Updated upstream
    private void initMotor(CANSparkMax motor) {
        motor.restoreFactoryDefaults();
        motor.setOpenLoopRampRate(Constants.RAMP_RATE);
        motor.setIdleMode(IdleMode.kBrake);
        motor.setSmartCurrentLimit(40);
    }

    private void setFollowers() {
        this.leftBack.follow(this.leftFront);
        this.rightBack.follow(this.rightFront);
    }

=======
>>>>>>> Stashed changes
    // public Rotation2d getRotation2d(){
    // double degrees = -MathUtil.inputModulus(this.pigeon.getYaw(), -180, 180);
    // return Rotation2d.fromDegrees(degrees);
    // }

    // public Pose2d getPose2d(){
    // return this.odometry.getPose2d();
    // }

    public void setCurvatureDrive(double speed, double rotation, boolean quickTurn) {
        this.speed = speed;
        this.rotation = rotation;
        this.quickTurn = quickTurn;
    }

    @Override
    public void periodic() {
        this.diffDrive.curvatureDrive(this.speed, this.rotation, this.quickTurn);
        SmartDashboard.putNumber("Drivetrain/speed", this.speed);
    }
}
