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
    private static final String[] TIERS = {"Basic", "Plus", "Premium"};
    // shown next to the tier, in the same order as TIERS
    private static final String[] FEES = {"$30 / month, 2 classes at a time",
            "$45 / month, 4 classes at a time", "$70 / month, 6 classes at a time"};

    private final JFrame frame = new JFrame("Register Member");
    private final UserHandler userHandler;
    private final JTextField nameField = new JTextField(16);
    private final JComboBox<String> tierBox = new JComboBox<>(TIERS);
    private final JLabel feeLabel = new JLabel(FEES[0]);

    public RegisterGUI(UserHandler userHandler) {
        this.userHandler = userHandler;

        // show the fee of the selected tier
        tierBox.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                feeLabel.setText(FEES[tierBox.getSelectedIndex()]);
            }
        });

        JButton registerButton = new JButton("Register");
        registerButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                register(nameField.getText().trim(), (String) tierBox.getSelectedItem());
            }
        });

        frame.setLayout(new GridLayout(0, 2, 5, 5));
        frame.add(new JLabel("Name:"));
        frame.add(nameField);
        frame.add(new JLabel("Membership:"));
        frame.add(tierBox);
        frame.add(new JLabel("Fee:"));
        frame.add(feeLabel);
        frame.add(new JLabel());
        frame.add(registerButton);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.pack();
        frame.setLocationByPlatform(true);
        frame.setVisible(true);
    }

    public void register(String name, String tier) {
        showMessage(userHandler.registerUser(name, tier));
    }

    public void showMessage(String memberId) {
        if (memberId != null) {
            JOptionPane.showMessageDialog(frame, "Member registered. Member ID: " + memberId);
            nameField.setText("");
        } else {
            JOptionPane.showMessageDialog(frame, "Could not register the member. The name must not be empty.");
        }
    }
}
