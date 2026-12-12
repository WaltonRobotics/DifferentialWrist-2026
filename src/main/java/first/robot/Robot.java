// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package first.robot;

import java.util.function.DoubleSupplier;

import edu.wpi.first.wpilibj.TimedRobot;
import edu.wpi.first.wpilibj2.command.CommandScheduler;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import edu.wpi.first.wpilibj2.command.button.Trigger;
import first.robot.subsystems.DifferentialWrist;

public class Robot extends TimedRobot {
    private CommandXboxController m_controller = new CommandXboxController(0);

    private DifferentialWrist m_wrist = new DifferentialWrist();

    private DoubleSupplier supp_controllerRightY = () -> m_controller.getRightY();
    private DoubleSupplier supp_controllerLeftY = () -> m_controller.getLeftY();

    private Trigger trg_wristToPos = m_controller.a();

    public Robot() {}

    public void configureBindings() {
        trg_wristToPos.onTrue(m_wrist.setWristPositionRotsCmd(0, 0));
    }

    @Override
    public void teleopInit() {
        m_wrist.setHome();
    }

    @Override
    public void robotPeriodic() {
        CommandScheduler.getInstance().run();

        m_wrist.setVelocityFrontRight(supp_controllerRightY.getAsDouble() * .1);
        m_wrist.setVelocityBackLeft(supp_controllerLeftY.getAsDouble() * .1);
    }
}
