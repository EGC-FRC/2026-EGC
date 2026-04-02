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
import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkMax;



import frc.robot.subsystems.ExampleSubsystem;
import edu.wpi.first.wpilibj2.command.Command;

public class ExampleCommand extends SubsystemBase{  

  
// //Define m_robotDrive

//   private  final DifferentialDrive m_robotDrive;
//   private final SparkMax m_leftfrontMotor = new SparkMax(1,MotorType.kBrushed);
//   private final SparkMax m_leftbackMotor = new SparkMax(1,MotorType.kBrushed); 
//   private final SparkMax m_rightfrontMotor = new SparkMax(1,MotorType.kBrushed); 
//   private final SparkMax m_rightbackMotor = new SparkMax(1,MotorType.kBrushed); 

//   public Drive() {
//     //Constructor 
//     // We need to invert one side of the drivetrain so that positive voltages
//     // result in both sides moving forward. Depending on how your robot's
//     // gearbox is constructed, you might have to invert the left side instead.
//     SparkMaxConfig globalConfig = new SparkMaxConfig();
//     globalConfig.smartCurrentLimit(50).idleMode(IdleMode.kBrake);

//     SparkMaxConfig rightLeaderConfig = new SparkMaxConfig();
//     SparkMaxConfig rightFollowerConfig = new SparkMaxConfig();

//     SparkMaxConfig leftLeaderConfig = new SparkMaxConfig();
//     SparkMaxConfig leftFollowerConfig = new SparkMaxConfig();

//     rightLeaderConfig.apply(globalConfig).inverted(true);
//     rightFollowerConfig.apply(globalConfig).follow(m_rightfrontMotor);

//     leftLeaderConfig.apply(globalConfig).inverted(true);
//     leftFollowerConfig.apply(globalConfig).follow(m_leftfrontMotor);

//     m_rightfrontMotor.configure(rightLeaderConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
//     m_rightbackMotor.configure(rightFollowerConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);

//     m_leftfrontMotor.configure(leftLeaderConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
//     m_leftbackMotor.configure(leftFollowerConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);

//     m_rightfrontMotor.setInverted(true);
//     m_rightbackMotor.setInverted(true);
//     m_leftfrontMotor.setInverted(true);
//     m_leftbackMotor.setInverted(true);

//     m_robotDrive = new DifferentialDrive(m_leftfrontMotor::set, m_rightfrontMotor::set); 
   

//     SendableRegistry.addChild(m_robotDrive, m_leftfrontMotor);
//     SendableRegistry.addChild(m_robotDrive, m_leftbackMotor);
//     SendableRegistry.addChild(m_robotDrive, m_rightfrontMotor);
//     SendableRegistry.addChild(m_robotDrive, m_rightbackMotor);
  
//   }
// }

//   //COMMANDS




// /** An example command that uses an example subsystem. */
// public class ExampleCommand extends Command {
//   @SuppressWarnings("PMD.UnusedPrivateField")
//   private final ExampleSubsystem m_subsystem;

//   /**
//    * Creates a new ExampleCommand.
//    *
//    * @param subsystem The subsystem used by this command.
//    */
//   public ExampleCommand(ExampleSubsystem subsystem) {
//     m_subsystem = subsystem;
//     // Use addRequirements() here to declare subsystem dependencies.
//     addRequirements(subsystem);
//   }

//   //FUNCTIONS
//   veride

//   //TankDrive, Stop

//   //PERIODIC
//    @Override
//   public void initialize() {}

//   // Called every time the scheduler runs while the command is scheduled.
//   @Override
//   public void execute() {
  
//   }

//   // Called once the command ends or is interrupted.
//   @Override
//   public void end(boolean interrupted) {}

//   // Returns true when the command should end.
//   @Override
//   public boolean isFinished() {
//     return false;
//   }
}

    
  
    /** Called once at the beginning of the robot program. */
