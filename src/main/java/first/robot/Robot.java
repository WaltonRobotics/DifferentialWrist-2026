// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package first.robot;

import java.util.function.DoubleSupplier;

import edu.wpi.first.wpilibj.TimedRobot;
import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj2.command.CommandScheduler;
import first.robot.Constants;
import first.robot.subsystems.DifferentialWrist;

public class Robot extends TimedRobot {
    private XboxController m_controller = new XboxController(0);

    private DifferentialWrist m_wrist = new DifferentialWrist();

    private DoubleSupplier supp_controllerLeftY = () -> m_controller.getLeftY();
    private DoubleSupplier supp_controllerRightY = () -> m_controller.getRightY();

    // private final Trigger trg_toggleEnableWrist = m_controller.a TODO: trigger is gone bruh

    public Robot() {}

    // public void configureBindings() {
    // }

    @Override
    public void robotPeriodic() {
        CommandScheduler.getInstance().run();

        m_wrist.setVelocityFrontRight(supp_controllerLeftY.getAsDouble() * .1);
        m_wrist.setVelocityBackLeft(supp_controllerRightY.getAsDouble() * .1);
    }
}
