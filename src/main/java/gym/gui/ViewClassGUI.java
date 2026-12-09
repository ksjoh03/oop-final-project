package gym.gui;

import gym.handler.ClassHandler;
import gym.model.GymClass;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

public class ViewClassGUI {
    private final JFrame frame;
    private final String memberId;
    private final ClassHandler classHandler;
    private final DefaultTableModel model = new DefaultTableModel(
            new String[] {"Id", "Start", "End", "Level", "Size", "Booked"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    private final JTable table = new JTable(model);

    public ViewClassGUI(String role, String memberId, ClassHandler classHandler) {
        this.frame = new JFrame("Classes (" + role + ")");
        this.memberId = memberId;
        this.classHandler = classHandler;

        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JButton button;
        if (role.equals("Member")) {
            button = new JButton("Book");
            button.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    int classId = getSelectedClassId();
                    if (classId != -1) {
                        bookClass(classId);
                    }
                }
            });
        } else {
            button = new JButton("Remove");
            button.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    int classId = getSelectedClassId();
                    if (classId != -1) {
                        remove(classId);
                    }
                }
            });
        }
        JPanel buttons = new JPanel(new FlowLayout());
        buttons.add(button);

        frame.add(new JScrollPane(table), BorderLayout.CENTER);
        frame.add(buttons, BorderLayout.SOUTH);
        display();
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(600, 300);
        frame.setLocationByPlatform(true);
        frame.setVisible(true);
    }

    public void display() {
        List<GymClass> classes = classHandler.getClasses();
        // sort by start time (the yyyy-MM-dd HH:mm text sorts in date order)
        Collections.sort(classes, new Comparator<GymClass>() {
            public int compare(GymClass a, GymClass b) {
                return a.getStartTime().compareTo(b.getStartTime());
            }
        });
        model.setRowCount(0);
        for (GymClass c : classes) {
            model.addRow(new Object[] {c.getClassId(), c.getStartTime(), c.getEndTime(),
                    c.getLevel(), c.getSize(), c.getBookedCount()});
        }
    }

    public void bookClass(int classId) {
        boolean result = classHandler.bookClass(memberId, classId);
        showResult(result);
        display();
    }

    public void remove(int classId) {
        classHandler.removeClass(classId);
        display();
    }

    public void showResult(boolean result) {
        if (result) {
            JOptionPane.showMessageDialog(frame, "Booked successfully.");
        } else {
            JOptionPane.showMessageDialog(frame, "Could not book this class (it may be full, overlap with another booking, "
                    + "already be booked, or exceed your membership limit).");
        }
    }

    // returns the id of the selected class, or -1 if no row is selected
    private int getSelectedClassId() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(frame, "Please select a class.");
            return -1;
        }
        return (Integer) model.getValueAt(row, 0);
    }
}
