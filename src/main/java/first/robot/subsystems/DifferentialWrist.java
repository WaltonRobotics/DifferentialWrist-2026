package first.robot.subsystems;

import com.ctre.phoenix6.controls.VelocityVoltage;
import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import first.robot.Constants;
import static first.robot.Constants.WristK.*;

public class DifferentialWrist extends SubsystemBase {
    private final TalonFX m_front = new TalonFX(kFrontCANID, Constants.kCANBus);
    private final TalonFX m_back = new TalonFX(kBackCANID, Constants.kCANBus);

    private final VelocityVoltage m_frontVelocityRequest = new VelocityVoltage(0).withEnableFOC(false);
    private final VelocityVoltage m_backVelocityRequest = new VelocityVoltage(0).withEnableFOC(false);

    private final String kFrontLogTab = "/Front";
    private final String kBackLogTab = "/Back";

    // TODO: add encoders

    public DifferentialWrist() {
        m_front.getConfigurator().apply(kFrontTalonFXConfiguration);
        m_back.getConfigurator().apply(kBackTalonFXConfiguration);
    }

    public void setVelocityFront(double RPS) {
        m_front.setControl(m_frontVelocityRequest.withVelocity(RPS));
    }

    public Command setVelocityFrontCmd(double RPS) {
        return Commands.run(() -> m_front.setControl(m_frontVelocityRequest.withVelocity(RPS)));
    }

     public void setVelocityBack(double RPS) {
        m_back.setControl(m_backVelocityRequest.withVelocity(RPS));
    }

    public Command setVelocityBackCmd(double RPS) {
        return Commands.run(() -> m_back.setControl(m_backVelocityRequest.withVelocity(RPS)));
    }

    public void setVelocityFrontBack(double RPS) {
        setVelocityFront(RPS);
        setVelocityBack(RPS);
    }

    public Command setVelocityFrontBackCmd(double RPS) {
        return Commands.parallel(
            setVelocityFrontCmd(RPS),
            setVelocityBackCmd(RPS)
        );
    }

    /*
    setVelocityFront(double RPS)

    setVelocityBack(double RPS)

    setPositionFront(Rotations rots)

    setPositionBack(Rotations rots)

    getVelocityFront()

    getVelocityBack()

    getPositionFront()

    getPositionBack()

    tiltPivot(idk)

    rotateHand(idk)

     */
}
