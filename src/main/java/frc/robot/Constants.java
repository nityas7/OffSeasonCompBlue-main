package frc.robot;

import edu.wpi.first.wpilibj.XboxController.Button;;

public class Constants {

    public static final class MotorIDConstants {
        public static final int k_TopShooterKrakenID = 20;
        public static final int k_BottomShooterKrakenID = 21;
    }

    public static final class ShooterConstants {
        public static final double k_topShootSpeed = 0.5;
        public static final double k_bottomShootSpeed = 0.5;
        public static final double k_reverseSpeed = 0.5;
    }
    
    public static final class ControllerConstants {
        public static final int k_rightBumper = Button.kRightBumper.value;
        public static final int k_leftBumper = Button.kLeftBumper.value;
        public static final int k_Start = Button.kStart.value;
    }
}
