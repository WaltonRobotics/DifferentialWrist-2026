// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package first.robot;

import org.wpilib.command3.Scheduler;
import org.wpilib.command3.Trigger;
import org.wpilib.command3.button.CommandGamepad;
import org.wpilib.driverstation.XboxController;
import org.wpilib.event.EventLoop;
import org.wpilib.framework.OpModeRobot;
import first.robot.Constants;
import first.robot.mechanisms.DifferentialWrist;

public class Robot extends OpModeRobot {
    private XboxController m_controller = new XboxController(0);

    private DifferentialWrist m_wrist = new DifferentialWrist();

    // private final Trigger trg_toggleEnableWrist = m_controller.a TODO: trigger is gone bruh

    public Robot() {}

    // public void configureBindings() {
        
    // }

    

    @Override
    public void robotPeriodic() {
        Scheduler.getDefault().run();

        m_wrist.setVelocityFront(m_controller.getLeftY() * 5);
        m_wrist.setVelocityBack(m_controller.getRightY() * 5);
    }
}
