package frc.robot.subsystems;

import edu.wpi.first.wpilibj.Joystick;
import edu.wpi.first.util.sendable.SendableRegistry;
import edu.wpi.first.wpilibj.TimedRobot;
import edu.wpi.first.wpilibj.drive.DifferentialDrive;
import edu.wpi.first.wpilibj.motorcontrol.PWMSparkMax;
import edu.wpi.first.wpilibj.motorcontrol.Spark;
import edu.wpi.first.wpilibj.PS4Controller;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import java.util.function.DoubleSupplier;

import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkMax;



import frc.robot.subsystems.ExampleSubsystem;
import edu.wpi.first.wpilibj2.command.Command;

public class Drive extends SubsystemBase{  

  
//Define m_robotDrive

  private  final DifferentialDrive m_robotDrive;
  private final SparkMax m_leftfrontMotor = new SparkMax( 11,MotorType.kBrushed);
  private final SparkMax m_leftbackMotor = new SparkMax(10,MotorType.kBrushed); 
  private final SparkMax m_rightfrontMotor = new SparkMax(9,MotorType.kBrushed); 
  private final SparkMax m_rightbackMotor = new SparkMax(8,MotorType.kBrushed); 

  public Drive() {
    //Constructor 
    // We need to invert one side of the drivetrain so that positive voltages
    // result in both sides moving forward. Depending on how your robot's
    // gearbox is constructed, you might have to invert the left side instead.
    SparkMaxConfig globalConfig = new SparkMaxConfig();
    globalConfig.smartCurrentLimit(50).idleMode(IdleMode.kBrake);

    SparkMaxConfig rightLeaderConfig = new SparkMaxConfig();
    SparkMaxConfig rightFollowerConfig = new SparkMaxConfig();

    SparkMaxConfig leftLeaderConfig = new SparkMaxConfig();
    SparkMaxConfig leftFollowerConfig = new SparkMaxConfig();

    rightLeaderConfig.apply(globalConfig).inverted(true);
    rightFollowerConfig.apply(globalConfig).follow(m_rightfrontMotor);

    leftLeaderConfig.apply(globalConfig).inverted(true);
    leftFollowerConfig.apply(globalConfig).follow(m_leftfrontMotor);

    m_rightfrontMotor.configure(rightLeaderConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
    m_rightbackMotor.configure(rightFollowerConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);

    m_leftfrontMotor.configure(leftLeaderConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
    m_leftbackMotor.configure(leftFollowerConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);

    m_rightfrontMotor.setInverted(true);
    m_rightbackMotor.setInverted(true);
    m_leftfrontMotor.setInverted(true);
    m_leftbackMotor.setInverted(true);

    m_robotDrive = new DifferentialDrive(m_leftfrontMotor::set, m_rightfrontMotor::set); 
   

    SendableRegistry.addChild(m_robotDrive, m_leftfrontMotor);
    SendableRegistry.addChild(m_robotDrive, m_leftbackMotor);
    SendableRegistry.addChild(m_robotDrive, m_rightfrontMotor);
    SendableRegistry.addChild(m_robotDrive, m_rightbackMotor);
  
  }


  //COMMANDS



  public Command TankDrives(DoubleSupplier leftStick, DoubleSupplier rightStick) { 
    return run(
        () -> {
          tankDrive(leftStick, rightStick);
        });
  }


  //FUNCTIONS

  @Override
  public void periodic () {
    // This method will be called once per scheduler run
    
  }

  @Override
  public void simulationPeriodic() {
    // This method will be called once per scheduler run during simulation
  }

  
  private void tankDrive(DoubleSupplier leftstick,DoubleSupplier rightstick) {
    //add your driving code in here
     // In your Execute method

    //Define what leftspeed and rightspeed are
    double leftspeed = 0;
    double rightspeed = 0; 

    if (leftstick.getAsDouble() > 0.05 && leftstick.getAsDouble() < -0.05) {

    } else {
      //leftspeed = leftstick.getAsDouble()
      //rightspeed = rightstick.getAsDouble()
    }

    m_robotDrive.tankDrive(leftspeed = leftstick.getAsDouble(), rightspeed = rightstick.getAsDouble());
  }
}