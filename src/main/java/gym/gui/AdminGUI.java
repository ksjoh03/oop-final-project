package gym.gui;

import gym.handler.ClassHandler;
import gym.handler.UserHandler;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;

public class AdminGUI {
    private final JFrame frame = new JFrame("Administrator");
    private final ClassHandler classHandler;
    private final UserHandler userHandler;

    public AdminGUI(ClassHandler classHandler, UserHandler userHandler) {
        this.classHandler = classHandler;
        this.userHandler = userHandler;

        JButton viewClassesButton = new JButton("View classes");
        viewClassesButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                viewClasses();
            }
        });
        JButton addClassButton = new JButton("Add class");
        addClassButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                addClass();
            }
        });
        JButton registerButton = new JButton("Register member");
        registerButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                registerMember();
            }
        });

        frame.setLayout(new GridLayout(0, 1, 5, 5));
        frame.add(viewClassesButton);
        frame.add(addClassButton);
        frame.add(registerButton);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(300, 160);
        frame.setLocationByPlatform(true);
        frame.setVisible(true);
    }

    public void viewClasses() {
        new ViewClassGUI("Administrator", null, classHandler);
    }

    public void addClass() {
        new AddClassGUI(classHandler);
    }

    public void registerMember() {
        new RegisterGUI(userHandler);
    }
}
