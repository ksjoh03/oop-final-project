package gym.gui;

import gym.handler.ClassHandler;
import gym.handler.UserHandler;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class MainGUI {
    private final JFrame frame = new JFrame("Gym Booking System");
    private final JTextField idField = new JTextField(15);
    private final JButton loginButton = new JButton("Log in");
    private final ClassHandler classHandler;
    private final UserHandler userHandler;

    public MainGUI(ClassHandler classHandler, UserHandler userHandler) {
        this.classHandler = classHandler;
        this.userHandler = userHandler;

        JPanel panel = new JPanel(new FlowLayout());
        panel.add(new JLabel("ID:"));
        panel.add(idField);
        panel.add(loginButton);
        loginButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                login(idField.getText());
            }
        });
        // pressing Enter in the text field also logs in
        idField.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                login(idField.getText());
            }
        });

        frame.add(panel, BorderLayout.CENTER);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    public void login(String id) {
        String trimmed = id.trim();
        if (trimmed.isEmpty()) {
            showError("Please enter an ID.");
        } else if (trimmed.equals("admin")) {
            new AdminGUI(classHandler, userHandler);
        } else if (userHandler.getUser(trimmed) != null) {
            new MemberGUI(trimmed, classHandler, userHandler);
        } else {
            showError("Unknown ID: " + trimmed);
        }
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(frame, message, "Login failed", JOptionPane.ERROR_MESSAGE);
    }
}
