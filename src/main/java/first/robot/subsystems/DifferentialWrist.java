package first.robot.subsystems;

import com.ctre.phoenix6.controls.MotionMagicDutyCycle;
import com.ctre.phoenix6.controls.VelocityVoltage;
import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.math.MathUtil;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import first.robot.Constants;
import first.util.WaltLogger;
import first.util.WaltLogger.DoubleLogger;

import static edu.wpi.first.units.Units.Rotations;
import static first.robot.Constants.WristK.*;

public class DifferentialWrist extends SubsystemBase {
    private final TalonFX m_frontRight = new TalonFX(kFrontRightCANID, Constants.kCANBus);
    private final TalonFX m_backLeft = new TalonFX(kBackLeftCANID, Constants.kCANBus);

    private final VelocityVoltage m_frontRightVelocityRequest = new VelocityVoltage(0).withEnableFOC(false);
    private final VelocityVoltage m_backLeftVelocityRequest = new VelocityVoltage(0).withEnableFOC(false);

    private final MotionMagicDutyCycle m_frontRightMMDCRequest = new MotionMagicDutyCycle(Rotations.of(0));
    private final MotionMagicDutyCycle m_backLeftMMDCRequest = new MotionMagicDutyCycle(Rotations.of(0));

    private final String kFrontRightLogTab = "/FrontRight";
    private final String kBackLeftLogTab = "/BackLeft";

    private final DoubleLogger log_frontRightPositionRots = WaltLogger.logDouble(kFrontRightLogTab, "positionRPS");
    private final DoubleLogger log_backLeftPositionRots = WaltLogger.logDouble(kBackLeftLogTab, "positionRots");
    private final DoubleLogger log_frontRightSpeedRPS = WaltLogger.logDouble(kFrontRightLogTab, "speedRPS");
    private final DoubleLogger log_backLeftSpeedRPS = WaltLogger.logDouble(kBackLeftLogTab, "speedRPS");

    // TODO: add encoders

    public DifferentialWrist() {
        m_frontRight.getConfigurator().apply(kFrontRightTalonFXConfiguration);
        m_backLeft.getConfigurator().apply(kBackLeftTalonFXConfiguration);
    }

    // homing method for encoder cope
    public void setHome() {
        m_frontRight.setPosition(0);
        m_backLeft.setPosition(0);
    }

    // VELOCITY METHODS
    public void setVelocityFrontRight(double RPS) {
        m_frontRight.setControl(m_frontRightVelocityRequest.withVelocity(RPS));
    }

    public Command setVelocityFrontRightCmd(double RPS) {
        return runOnce(() -> setVelocityFrontRight(RPS));
    }

     public void setVelocityBackLeft(double RPS) {
        m_backLeft.setControl(m_backLeftVelocityRequest.withVelocity(RPS));
    }

    public Command setVelocityBackLeftCmd(double RPS) {
        return runOnce(() -> setVelocityBackLeft(RPS));
    }

    public void setVelocityFrontRightBackLeft(double RPS) {
        setVelocityFrontRight(RPS);
        setVelocityBackLeft(RPS);
    }

    public Command setVelocityFrontRightBackLeftCmd(double RPS) {
        return Commands.parallel(
            setVelocityFrontRightCmd(RPS),
            setVelocityBackLeftCmd(RPS)
        );
    }

    // POSITION METHODS
    public void setPositionFrontRight(double rots) {
        m_frontRight.setControl(m_frontRightMMDCRequest.withPosition(rots));
    }

    public Command setPositionFrontRightCmd(double rots) {
        return runOnce(() -> setPositionFrontRight(rots));
    }

     public void setPositionBackLeft(double rots) {
        m_backLeft.setControl(m_backLeftMMDCRequest.withPosition(rots));
    }

    public Command setPositionBackLeftCmd(double rots) {
        return runOnce(() -> setPositionBackLeft(rots));
    }

    public void setPositionFrontRightBackLeft(double rots) {
        setPositionFrontRight(rots);
        setPositionBackLeft(rots);
    }

    public Command setPositionFrontRightBackLeftCmd(double rots) {
        return Commands.parallel(
            setPositionFrontRightCmd(rots),
            setPositionBackLeftCmd(rots)
        );
    }

    // IMPORTANT METHODS
    public double getPivotTiltRots() {
        return (m_frontRight.getPosition().getValueAsDouble() + m_backLeft.getPosition().getValueAsDouble()) / 2;
    }

    public double getHandTwistRots() {
        return (m_frontRight.getPosition().getValueAsDouble() - m_backLeft.getPosition().getValueAsDouble()) / 2;
    }

    public void setPivotTiltRots(double tiltRots) {
        setWristPositionRots(tiltRots, getHandTwistRots());
    }

    public Command setPivotTiltRotsCmd(double tiltRots) {
        return setWristPositionRotsCmd(tiltRots, getHandTwistRots());
    }

    public void setHandTwistRots(double twistRots) {
        setWristPositionRots(getPivotTiltRots(), twistRots);
    }

    public Command setHandTwistRotsCmd(double twistRots) {
        return setWristPositionRotsCmd(getPivotTiltRots(), twistRots);
    }

    public void setWristPositionRots(double tiltRots, double twistRots) {
        double clampedTiltRots = MathUtil.clamp(tiltRots, kPivotMinRots, kPivotMaxRots);
        setPositionFrontRight(clampedTiltRots + twistRots);
        setPositionBackLeft(clampedTiltRots - twistRots);
    }

    public Command setWristPositionRotsCmd(double tiltRots, double twistRots) {
        double clampedTiltRots = MathUtil.clamp(tiltRots, kPivotMinRots, kPivotMaxRots);
        return runOnce(() -> {
            setPositionFrontRight(clampedTiltRots + twistRots);
            setPositionBackLeft(clampedTiltRots - twistRots);
        });
    }

    @Override
    public void periodic() {
        log_frontRightPositionRots.accept(m_frontRight.getPosition().getValueAsDouble());
        log_backLeftPositionRots.accept(m_backLeft.getPosition().getValueAsDouble());
        log_frontRightSpeedRPS.accept(m_frontRight.getVelocity().getValueAsDouble());
        log_backLeftSpeedRPS.accept(m_backLeft.getVelocity().getValueAsDouble());
    }

    /*
    --- EXPLAINATION ---

                                       planet gear
                                      _____________
                                    |\\___________//| 
                                    | |           | |
                           sun gear | |           | | sun gear
                                    | |           | |
                                    | |           | |
                                    |/             \|

    The fundamental mechanism of the differential wrist consists of 3 bevel gears of equal diameter and a 45° bevel angle mounted at 90° to each other, forming 3 sides of a square.
    The two gears on the side are called sun gears, and the central gear is called the planet gear.
    Each Kraken x60 motor controls the rotation of one of the two sun gears.
        The motor on the front side of the wrist powers the right sun gear, hence the name frontRight.
        The motor on the back side of the wrist powers the left sun gear, hence the name backLeft.
    The differential property comes from the fact that the movement of the planet gear is controlled based on the movement of both the sun gears.
        The planetary gear has ways it can move: the orbit and the spin.
        The orbit is the movement where planet gear rotates about the central axis (the axis that both the sun gears are on).
            This corresponds directly to the movement of the pivot tilt.
        The spin is the movement where planet gear rotates about its own axis.
            This corresponds directly to the movement of the hand twist.
    Both the tilt and the twist angular positions of the planet gear have a surprisingly simple mathematical formula based on the angular positions of the sun gears.
        Tilt position = (θ₁ + θ₂)/2; i.e. the angular position of the planet gear about the central axis is the average of the angular positions of the sun gears.
        Spin position = (θ₁ - θ₂)/2; i.e. the angular position of the planet gear about its own axis is half of the difference in angular positions of the sun gears.
        Positive for the angular position of the sun gears is also clockwise looking from the left side of the wrist.
    Similarly, both the tilt and the twist angular velocities of the planet gear also have a surprisingly simple mathematical formula based on the angular velocities of the sun gears.
        Tilt speed = (ω₁ + ω₂)/2; i.e. the angular velocity of the planet gear about the central axis is the average of the angular velocities of the sun gears.
        Twist speed = (ω₁ - ω₂)/2; i.e. the angular velocity of the planet gear about its own axis is half of the difference in angular velocities of the sun gears.
        Positive for the angular velocities of the sun gears is clockwise looking from the left side of the wrist.
    These simple relationships allow us to derive equations for controlling the tilt and twist angular positions and angular velocities of the planet gear.
        For tilt only, controlling the planet gear to a certain angular position or angular velocity is done by setting both the sun gears to that same angular position or angular velocity.
            2(tilt position) = θ₁ + θ₂ -> θ₁ = θ₂ = tilt position.
            2(tilt speed) = ω₁ + ω₂ -> ω₁ = ω₂ = tilt speed.
        For twist only, controlling the planet gear to a certain angular position or angular velocity is done by setting one sun gear to that same angular position or angular velocity and the other sun gear to the opposite angular position or angular velocity.
            2(twist position) = θ₁ - θ₂ -> θ₁ = -θ₂ = twist position.
            2(twist speed) = ω₁ - ω₂ -> ω₁ = -ω₂ = twist speed.
        However, it is likely that on a real robot we will want to control tilt and twist simultaneously.
        The above formulas can simply be combined together to create a formula that translates a combination of tilt and twist angular position or angular velocity for the planet gear directly to individual angular positions or angular velocities for both sun gears.
            θ₁ = tilt position for tilt only and θ₁ = twist position for twist only, so for both θ₁ = tilt position + twist position.
            θ₂ = tilt position for tilt only and θ₂ = -twist position for twist only, so for both θ₂ = tilt position - twist position.
            ω₁ = tilt speed for tilt only and ω₁ = twist speed for twist only, so for both ω₁ = tilt speed + twist speed.
            ω₂ = tilt speed for tilt only and ω₂ = -twist speed for twist only, so for both ω₂ = tilt speed - twist speed.
        Using these equations, we can control the wrist to any tilt or twist angular position or angular velocity we desire.
    */

    /*
    setVelocityFrontRight(double RPS)

    setVelocityBackLeft(double RPS)

    setPositionFrontRight(Rotations rots)

    setPositionBackLeft(Rotations rots)

    getVelocityFrontRight()

    getVelocityBackLeft()

    getPositionFrontRight()

    getPositionBackLeft()

    tiltPivot(idk)

    twistHand(idk)

    */
}
