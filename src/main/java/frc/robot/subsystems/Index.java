package frc.robot.subsystems;
// things to do:
// import motors - cim motor on a SparkMax - done
// initialize motors x done
// passthrough command x done
// stop command x 
// set voltage command x done
// set speed command x



import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import edu.wpi.first.util.sendable.SendableRegistry;


public class Index extends SubsystemBase{
    private SparkMax indexMotor = new SparkMax(1, MotorType.kBrushed);

    //CONSTRUCTOR 
    public Index() {
        indexMotor.setInverted(true); //MODIFY TO BE YOUR MOTOR
    }

    //COMMANDS
    public Command PassThrough() {
        return runOnce(
            () -> {
                //ADD YOUR FUNCTIONS IN HERE
            
        });
    }
    
    //Stop command
    public Command stop() {
        return runOnce(
            () -> {
                //ADD YOUR FUNCTIONS IN HERE
            });
        }



    //FUNCTIONS
    private void setIndexMotor() {
      indexMotor.set(0.5);
    }

    @Override
    public void periodic() {
        // This method will be called once per scheduler run
        
    }

    @Override
    public void simulationPeriodic() {
        // This method will be callduler run during simulationed once per sche
    }

}


