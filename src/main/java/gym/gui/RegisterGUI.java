package gym.gui;

import gym.handler.UserHandler;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class RegisterGUI {
    private final JFrame frame = new JFrame("Register Member");
    private final UserHandler userHandler;
    private final JTextField nameField = new JTextField(16);
    private final JTextField idField = new JTextField(16);
    private final JComboBox<String> tierBox = new JComboBox<>(new String[] {"Basic", "Plus", "Premium"});

    public RegisterGUI(UserHandler userHandler) {
        this.userHandler = userHandler;

        JButton registerButton = new JButton("Register");
        registerButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                register(nameField.getText().trim(), idField.getText().trim(),
                        (String) tierBox.getSelectedItem());
            }
        });

        frame.setLayout(new GridLayout(0, 2, 5, 5));
        frame.add(new JLabel("Name:"));
        frame.add(nameField);
        frame.add(new JLabel("Member id:"));
        frame.add(idField);
        frame.add(new JLabel("Tier:"));
        frame.add(tierBox);
        frame.add(new JLabel());
        frame.add(registerButton);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.pack();
        frame.setLocationByPlatform(true);
        frame.setVisible(true);
    }

    public void register(String name, String id, String tier) {
        showMessage(userHandler.registerUser(name, id, tier));
    }

    public void showMessage(boolean isSuccess) {
        if (isSuccess) {
            JOptionPane.showMessageDialog(frame, "Member registered.");
            nameField.setText("");
            idField.setText("");
        } else {
            JOptionPane.showMessageDialog(frame, "Could not register the member. The name and id must not be empty, "
                    + "the id must not already exist, and the id \"admin\" is reserved.");
        }
    }
}
