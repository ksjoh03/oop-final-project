package gym.gui;

import gym.handler.ClassHandler;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class AddClassGUI {
    private static final String[] DAYS = {"Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun"};
    private static final String[] TIMES = {"06:00", "07:00", "08:00", "09:00", "10:00", "11:00", "12:00", "13:00",
            "14:00", "15:00", "16:00", "17:00", "18:00", "19:00", "20:00", "21:00"};
    private static final String[] LEVELS = {"Standard", "Premium"};

    private final JFrame frame = new JFrame("Add Class");
    private final ClassHandler classHandler;
    private final JTextField nameField = new JTextField(16);
    private final JTextField trainerField = new JTextField(16);
    private final JTextField capacityField = new JTextField(16);
    private final JComboBox<String> dayBox = new JComboBox<>(DAYS);
    private final JComboBox<String> timeBox = new JComboBox<>(TIMES);
    private final JComboBox<String> levelBox = new JComboBox<>(LEVELS);

    public AddClassGUI(ClassHandler classHandler) {
        this.classHandler = classHandler;

        JButton submitButton = new JButton("Submit");
        submitButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int capacity;
                try {
                    capacity = Integer.parseInt(capacityField.getText().trim());
                } catch (NumberFormatException ex) {
                    showMessage(false);
                    return;
                }
                inputClassInfo(nameField.getText().trim(), trainerField.getText().trim(),
                        (String) dayBox.getSelectedItem(), (String) timeBox.getSelectedItem(),
                        capacity, (String) levelBox.getSelectedItem());
            }
        });

        frame.setLayout(new GridLayout(0, 2, 5, 5));
        frame.add(new JLabel("Class name:"));
        frame.add(nameField);
        frame.add(new JLabel("Trainer:"));
        frame.add(trainerField);
        frame.add(new JLabel("Capacity:"));
        frame.add(capacityField);
        frame.add(new JLabel("Day:"));
        frame.add(dayBox);
        frame.add(new JLabel("Time:"));
        frame.add(timeBox);
        frame.add(new JLabel("Level:"));
        frame.add(levelBox);
        frame.add(new JLabel());
        frame.add(submitButton);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.pack();
        frame.setLocationByPlatform(true);
        frame.setVisible(true);
    }

    public void inputClassInfo(String name, String trainer, String day, String time, int capacity, String level) {
        showMessage(classHandler.addClass(name, trainer, day, time, capacity, level));
    }

    public void showMessage(boolean isSuccess) {
        if (isSuccess) {
            JOptionPane.showMessageDialog(frame, "Class added.");
            nameField.setText("");
            trainerField.setText("");
            capacityField.setText("");
        } else {
            JOptionPane.showMessageDialog(frame, "Could not add the class. Check that the name and trainer "
                    + "are not empty and the capacity is a positive number.");
        }
    }
}
