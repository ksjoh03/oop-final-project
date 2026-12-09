package gym.gui;

import gym.handler.ClassHandler;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class AddClassGUI {
    private final JFrame frame = new JFrame("Add Class");
    private final ClassHandler classHandler;
    private final JTextField startField = new JTextField(16);
    private final JTextField endField = new JTextField(16);
    private final JTextField sizeField = new JTextField(16);
    private final JTextField levelField = new JTextField(16);

    public AddClassGUI(ClassHandler classHandler) {
        this.classHandler = classHandler;

        JButton submitButton = new JButton("Submit");
        submitButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int size;
                try {
                    size = Integer.parseInt(sizeField.getText().trim());
                } catch (NumberFormatException ex) {
                    showMessage(false);
                    return;
                }
                inputClassInfo(startField.getText().trim(), endField.getText().trim(),
                        size, levelField.getText().trim());
            }
        });

        frame.setLayout(new GridLayout(0, 2, 5, 5));
        frame.add(new JLabel("Start time (yyyy-MM-dd HH:mm):"));
        frame.add(startField);
        frame.add(new JLabel("End time (yyyy-MM-dd HH:mm):"));
        frame.add(endField);
        frame.add(new JLabel("Size:"));
        frame.add(sizeField);
        frame.add(new JLabel("Level:"));
        frame.add(levelField);
        frame.add(new JLabel());
        frame.add(submitButton);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.pack();
        frame.setLocationByPlatform(true);
        frame.setVisible(true);
    }

    public void inputClassInfo(String startTime, String endTime, int size, String level) {
        showMessage(classHandler.addClass(startTime, endTime, size, level));
    }

    public void showMessage(boolean isSuccess) {
        if (isSuccess) {
            JOptionPane.showMessageDialog(frame, "Class added.");
            startField.setText("");
            endField.setText("");
            sizeField.setText("");
            levelField.setText("");
        } else {
            JOptionPane.showMessageDialog(frame, "Could not add the class. Check that the times use yyyy-MM-dd HH:mm, "
                    + "the end is after the start, the size is a positive number "
                    + "and the level is not empty.");
        }
    }
}
