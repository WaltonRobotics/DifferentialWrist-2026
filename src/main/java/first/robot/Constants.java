package first.robot;

import com.ctre.phoenix6.CANBus;
import com.ctre.phoenix6.configs.CurrentLimitsConfigs;
import com.ctre.phoenix6.configs.FeedbackConfigs;
import com.ctre.phoenix6.configs.MotorOutputConfigs;
import com.ctre.phoenix6.configs.Slot0Configs;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.configs.VoltageConfigs;
import com.ctre.phoenix6.signals.InvertedValue;
import com.ctre.phoenix6.signals.NeutralModeValue;

public class Constants {
    public static final CANBus kCANBus = new CANBus("rio");

    public static final boolean kDebugLoggingEnabled = true;
    public static final boolean kDataLoggingEnabled = true;
    public static class WristK {
        public static final int kFrontRightCANID = 20;
        public static final int kBackLeftCANID = 21;

        public static final double kFrontRightGearing = 36.16;
        public static final double kBackLeftGearing = 36.16;

        public static final double kPivotMinRots = -0.24;
        public static final double kPivotMaxRots = 0.24;

        private static final Slot0Configs kFrontRightSlot0Configs = new Slot0Configs()
            .withKS(0)
            .withKV(0)
            .withKA(0)
            .withKP(1)
            .withKI(0)
            .withKD(0);
        private static final CurrentLimitsConfigs kFrontRightCurrentLimitsConfigs = new CurrentLimitsConfigs()
            .withStatorCurrentLimit(10)
            .withSupplyCurrentLimit(10);
        private static final MotorOutputConfigs kFrontRightOutputConfigs = new MotorOutputConfigs()
            .withInverted(InvertedValue.Clockwise_Positive)
            .withNeutralMode(NeutralModeValue.Brake);
        private static final FeedbackConfigs kFrontRightFeedbackConfigs = new FeedbackConfigs()
            .withSensorToMechanismRatio(kFrontRightGearing);
        private static final VoltageConfigs kFrontRightVoltageConfigs = new VoltageConfigs()
            .withPeakForwardVoltage(3)
            .withPeakReverseVoltage(3);
        public static final TalonFXConfiguration kFrontRightTalonFXConfiguration = new TalonFXConfiguration()
            .withSlot0(kFrontRightSlot0Configs)
            .withCurrentLimits(kFrontRightCurrentLimitsConfigs)
            .withMotorOutput(kFrontRightOutputConfigs)
            .withFeedback(kFrontRightFeedbackConfigs)
            .withVoltage(kFrontRightVoltageConfigs);

        public static final Slot0Configs kBackLeftSlot0Configs = new Slot0Configs()
            .withKS(0)
            .withKV(0)
            .withKA(0)
            .withKP(1)
            .withKI(0)
            .withKD(0);
        private static final CurrentLimitsConfigs kBackLeftCurrentLimitsConfigs = new CurrentLimitsConfigs()
            .withStatorCurrentLimit(10)
            .withSupplyCurrentLimit(10);
        private static final MotorOutputConfigs kBackLeftOutputConfigs = new MotorOutputConfigs()
            .withInverted(InvertedValue.Clockwise_Positive)
            .withNeutralMode(NeutralModeValue.Brake);
        private static final FeedbackConfigs kBackLeftFeedbackConfigs = new FeedbackConfigs()
            .withSensorToMechanismRatio(kBackLeftGearing);
        private static final VoltageConfigs kBackLeftVoltageConfigs = new VoltageConfigs()
            .withPeakForwardVoltage(3)
            .withPeakReverseVoltage(3);
        public static final TalonFXConfiguration kBackLeftTalonFXConfiguration = new TalonFXConfiguration()
            .withSlot0(kBackLeftSlot0Configs)
            .withCurrentLimits(kBackLeftCurrentLimitsConfigs)
            .withMotorOutput(kBackLeftOutputConfigs)
            .withFeedback(kBackLeftFeedbackConfigs)
            .withVoltage(kBackLeftVoltageConfigs);
    }
}
