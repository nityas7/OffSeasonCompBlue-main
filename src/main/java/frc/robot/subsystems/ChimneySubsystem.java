package frc.robot.subsystems;

import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.MotorIDConstants;
import frc.robot.Constants.ShooterConstants;

public class ChimneySubsystem extends SubsystemBase {

    private TalonFX m_topShooter;
    private TalonFX m_bottomShooter;
    
    public ChimneySubsystem(){
        m_topShooter = new TalonFX(MotorIDConstants.k_TopShooterKrakenID);
        m_bottomShooter = new TalonFX(MotorIDConstants.k_BottomShooterKrakenID);
    }

    public void reverse(){
        m_topShooter.set(-ShooterConstants.k_reverseSpeed);
        m_bottomShooter.set(-ShooterConstants.k_reverseSpeed);
    }

    public void shoot(){
        m_topShooter.set(ShooterConstants.k_topShootSpeed);
        m_bottomShooter.set(ShooterConstants.k_bottomShootSpeed);
    }

    public void stop(){
        m_topShooter.set(0);
        m_bottomShooter.set(0);
    }


    
    
}

