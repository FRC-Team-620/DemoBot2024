package frc.robot.controlboard;

import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import edu.wpi.first.wpilibj2.command.button.JoystickButton;
import edu.wpi.first.wpilibj2.command.button.Trigger;
import frc.robot.Constants;

public class SingleControl implements ControlBoard {
    private CommandXboxController driver;
    
    public SingleControl() {
        driver = new CommandXboxController(Constants.DRIVER_CONTROLLER_ID);
    }

    // ====Driver Controls====
    public double forward() {
        return driver.getRightTriggerAxis();
    }

    public double backward() {
        return driver.getLeftTriggerAxis();
    }

    public double rotate() {
        return driver.getRightX();
    }

    // ====Operator Controls====
    public Trigger intake() {
        return driver.x();
    }

    public Trigger extake() {
        return driver.y();
    }

    public Trigger shoot() {
        return driver.rightBumper();
    }
    
    
}
