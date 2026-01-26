package frc.robot.Commands;

import java.util.function.Supplier;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.Subsystems.ShooterSubsystem;

public class ShooterCommand extends Command{
    ShooterSubsystem shooter;
    Supplier<Double> velocityRPS;
    Supplier<Double> shooterAngleDeg;
    Supplier<Boolean> Shootingfn;

    public ShooterCommand(ShooterSubsystem shootersubsystem, Supplier<Double> shooterVelocityRPS, Supplier<Double> shootingAngleDeg, Supplier<Boolean> Shootingfunction){
        shooter = shootersubsystem;
        velocityRPS = shooterVelocityRPS;
        shooterAngleDeg = shootingAngleDeg;
        Shootingfn = Shootingfunction;
    }
    @Override
    public void execute(){
        if(Shootingfn.get() == true){
            shooter.applyVelocity(velocityRPS.get(), 0);
            // Apply position to the angler
        }else{
            shooter.applyVelocity(0, 0);
        }
    }
    @Override
    public boolean isFinished() {
        return false;
    }
}
