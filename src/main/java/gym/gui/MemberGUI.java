package gym.gui;

import gym.handler.ClassHandler;
import gym.handler.UserHandler;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingConstants;

public class MemberGUI {
    private final JFrame frame = new JFrame("Member");
    private final String memberId;
    private final ClassHandler classHandler;
    private final UserHandler userHandler;

    public MemberGUI(String memberId, ClassHandler classHandler, UserHandler userHandler) {
        this.memberId = memberId;
        this.classHandler = classHandler;
        this.userHandler = userHandler;

        JButton viewClassesButton = new JButton("View classes");
        viewClassesButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                viewClasses();
            }
        });
        JButton viewBookingsButton = new JButton("View my bookings");
        viewBookingsButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                viewMyBookings();
            }
        });

        frame.setLayout(new GridLayout(0, 1, 5, 5));
        String name = userHandler.getUser(memberId).getName();
        frame.add(new JLabel("Welcome, " + name, SwingConstants.CENTER));
        frame.add(viewClassesButton);
        frame.add(viewBookingsButton);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(300, 160);
        frame.setLocationByPlatform(true);
        frame.setVisible(true);
    }

    public void viewClasses() {
        new ViewClassGUI("Member", memberId, classHandler);
    }

    public void viewMyBookings() {
        ViewBookingGUI viewBookingGUI = new ViewBookingGUI(memberId, classHandler, userHandler);
        viewBookingGUI.show();
    }
}
