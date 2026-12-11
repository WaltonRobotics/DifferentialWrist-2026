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
    public static final CANBus kCANBus = new CANBus("wrist");

    public static class WristK {
        public static final int kFrontCANID = 20;
        public static final int kBackCANID = 21;

        public static final double kFrontGearing = 36.16;
        public static final double kBackGearing = 36.16;

        private static final Slot0Configs kFrontSlot0Configs = new Slot0Configs()
            .withKS(0)
            .withKV(0)
            .withKA(0)
            .withKP(1)
            .withKI(0)
            .withKD(0);
        private static final CurrentLimitsConfigs kFrontCurrentLimitsConfigs = new CurrentLimitsConfigs()
            .withStatorCurrentLimit(10)
            .withSupplyCurrentLimit(10);
        private static final MotorOutputConfigs kFrontOutputConfigs = new MotorOutputConfigs()
            .withInverted(InvertedValue.Clockwise_Positive)
            .withNeutralMode(NeutralModeValue.Brake);
        private static final FeedbackConfigs kFrontFeedbackConfigs = new FeedbackConfigs()
            .withSensorToMechanismRatio(kFrontGearing);
        private static final VoltageConfigs kFrontVoltageConfigs = new VoltageConfigs()
            .withPeakForwardVoltage(3)
            .withPeakReverseVoltage(3);
        public static final TalonFXConfiguration kFrontTalonFXConfiguration = new TalonFXConfiguration()
            .withSlot0(kFrontSlot0Configs)
            .withCurrentLimits(kFrontCurrentLimitsConfigs)
            .withMotorOutput(kFrontOutputConfigs)
            .withFeedback(kFrontFeedbackConfigs)
            .withVoltage(kFrontVoltageConfigs);

        public static final Slot0Configs kBackSlot0Configs = new Slot0Configs()
            .withKS(0)
            .withKV(0)
            .withKA(0)
            .withKP(1)
            .withKI(0)
            .withKD(0);
        private static final CurrentLimitsConfigs kBackCurrentLimitsConfigs = new CurrentLimitsConfigs()
            .withStatorCurrentLimit(10)
            .withSupplyCurrentLimit(10);
        private static final MotorOutputConfigs kBackOutputConfigs = new MotorOutputConfigs()
            .withInverted(InvertedValue.Clockwise_Positive)
            .withNeutralMode(NeutralModeValue.Brake);
        private static final FeedbackConfigs kBackFeedbackConfigs = new FeedbackConfigs()
            .withSensorToMechanismRatio(kFrontGearing);
        private static final VoltageConfigs kBackVoltageConfigs = new VoltageConfigs()
            .withPeakForwardVoltage(3)
            .withPeakReverseVoltage(3);
        public static final TalonFXConfiguration kBackTalonFXConfiguration = new TalonFXConfiguration()
            .withSlot0(kBackSlot0Configs)
            .withCurrentLimits(kBackCurrentLimitsConfigs)
            .withMotorOutput(kBackOutputConfigs)
            .withFeedback(kBackFeedbackConfigs)
            .withVoltage(kBackVoltageConfigs);
    }
}
