package frc.robot.Subsystems;

import com.ctre.phoenix6.configs.Slot0Configs;
import com.ctre.phoenix6.controls.VelocityVoltage;
import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.wpilibj.motorcontrol.MotorController;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class ShooterSubsystem extends SubsystemBase{
    private TalonFX shooterMotor = new TalonFX(0); 
    Slot0Configs slot0Configs = new Slot0Configs();

    public ShooterSubsystem(){
        // Add SysID coefficients later
        slot0Configs.kS = 0.1; // Add 0.1 V output to overcome static friction
        slot0Configs.kV = 0.12; // A velocity target of 1 rps results in 0.12 V output
        slot0Configs.kP = 0.11; // An error of 1 rps results in 0.11 V output
        slot0Configs.kI = 0; // no output for integrated error
        slot0Configs.kD = 0; // no output for error derivative

        shooterMotor.getConfigurator().apply(slot0Configs);
    }

    final VelocityVoltage m_request = new VelocityVoltage(0).withSlot(0);


    public void applyVelocity(double SpeedRPS, double Kg){
        shooterMotor.setControl(m_request.withVelocity(SpeedRPS).withFeedForward(Kg));
    }
}
