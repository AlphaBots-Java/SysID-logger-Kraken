package frc.robot;

import com.ctre.phoenix6.SignalLogger;

import edu.wpi.first.wpilibj.Joystick;
import edu.wpi.first.wpilibj.PS5Controller.Button;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.button.JoystickButton;
import edu.wpi.first.wpilibj2.command.sysid.SysIdRoutine;
import frc.robot.subsystems.MotorSubsystem;


public class OI {
    MotorSubsystem MotorID = new MotorSubsystem();
    Joystick leftJoy = new Joystick(0);
        JoystickButton button1 = new JoystickButton(leftJoy, 1),
                    button2 = new JoystickButton(leftJoy, 2),
                    button3 = new JoystickButton(leftJoy, 3),
                    button4 = new JoystickButton(leftJoy, 4),
                    button5 = new JoystickButton(leftJoy, 5),
                    button6 = new JoystickButton(leftJoy, 6);

    public void IO(){
        SmartDashboard.putBoolean("nkhjdsfbhyisdfg", false);
        button1.whileTrue(MotorID.sysIdQuasistatic(SysIdRoutine.Direction.kForward));
        button2.whileTrue(MotorID.sysIdQuasistatic(SysIdRoutine.Direction.kReverse));
        button3.whileTrue(MotorID.sysIdDynamic(SysIdRoutine.Direction.kForward));
        button4.whileTrue(MotorID.sysIdDynamic(SysIdRoutine.Direction.kReverse));
        button5.onTrue(Commands.runOnce(SignalLogger::start));
        button6.onTrue(Commands.runOnce(SignalLogger::stop));

    }
    }
