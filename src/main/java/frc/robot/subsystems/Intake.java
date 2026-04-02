package frc.robot.subsystems;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import edu.wpi.first.util.sendable.SendableRegistry;


public class Intake extends SubsystemBase{
    private SparkMax intakeMotor = new SparkMax(1, MotorType.kBrushed); 
    //CONSTRUCTOR 
    public Intake() {
        intakeMotor.setInverted(true);
    }

    //COMMANDS
    public Command intake_ball() { 
        return run(
            () -> {
                //ADD YOUR FUNCTIONS IN HERE
        });
    }
    
    //Stop command
    public Command stop_intake() { 
        return run(
            () -> {
                //ADD YOUR FUNCTIONS IN HERE
            });
        }



    //FUNCTIONS
    private void setIntakeMotor() { 
      intakeMotor.set(0.5);
    //   setIntakeMotor()
    }

    private void setIntakeStop () {
        intakeMotor.set(0); 
    }

    @Override
    public void periodic() {}

    @Override
    public void simulationPeriodic() {}

}
