package frc.robot.subsystems;

<<<<<<< Updated upstream
=======
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;

>>>>>>> Stashed changes
import edu.wpi.first.wpilibj.PowerDistribution;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;

public class Shooter extends SubsystemBase {
    private PowerDistribution pdp;
<<<<<<< Updated upstream
    private Spark motor = new Spark(Constants.SHOOTER_LEFT_ID);
    private Spark follower = new Spark(Constants.SHOOTER_RIGHT_ID);
=======
    private SparkMax motor = new SparkMax(Constants.SHOOTER_LEFT_ID, MotorType.kBrushless);
    private SparkMax follower = new SparkMax(Constants.SHOOTER_RIGHT_ID, MotorType.kBrushless);
>>>>>>> Stashed changes
    private double speed;
    private SparkMaxConfig config;

    public Shooter(PowerDistribution pdp) {
        this.pdp = pdp;
<<<<<<< Updated upstream
        this.motor.setInverted(false);
        this.motor.addFollower(follower);
=======

        config = new SparkMaxConfig();
        config
            .idleMode(IdleMode.kCoast)
            .smartCurrentLimit(20)
            .voltageCompensation(12)
            .inverted(true);
        config.signals.appliedOutputPeriodMs(20);
        
        motor.configure(config, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
        config.follow(Constants.SHOOTER_LEFT_ID);
        follower.configure(config, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
>>>>>>> Stashed changes
    }

    public void setSpeed(double speed) {
        this.motor.set(speed);
        this.speed = speed;
    }

    @Override
    public void periodic() {
        // SmartDashboard.putNumber("Shooter/speed", this.speed);
        SmartDashboard.putNumber("Shooter/left_amps", this.pdp.getCurrent(1));
        SmartDashboard.putNumber("Shooter/right_amps", this.pdp.getCurrent(2));
    }
}
