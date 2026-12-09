package gym.gui;

import gym.handler.ClassHandler;
import gym.handler.UserHandler;
import gym.model.GymClass;
import gym.model.User;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

public class ViewBookingGUI {
    private final JFrame frame = new JFrame("My Bookings");
    private final String memberId;
    private final ClassHandler classHandler;
    private final UserHandler userHandler;
    private final DefaultTableModel model = new DefaultTableModel(
            new String[] {"Id", "Start", "End", "Level"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    private final JTable table = new JTable(model);
    private final JLabel membershipLabel = new JLabel();

    public ViewBookingGUI(String memberId, ClassHandler classHandler, UserHandler userHandler) {
        this.memberId = memberId;
        this.classHandler = classHandler;
        this.userHandler = userHandler;

        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JButton cancelButton = new JButton("Cancel booking");
        cancelButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int row = table.getSelectedRow();
                if (row < 0) {
                    JOptionPane.showMessageDialog(frame, "Please select a booking.");
                    return;
                }
                cancelBooking((Integer) model.getValueAt(row, 0));
            }
        });
        JPanel buttons = new JPanel(new FlowLayout());
        buttons.add(cancelButton);

        frame.add(membershipLabel, BorderLayout.NORTH);
        frame.add(new JScrollPane(table), BorderLayout.CENTER);
        frame.add(buttons, BorderLayout.SOUTH);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(500, 300);
        frame.setLocationByPlatform(true);
    }

    public void show() {
        if (refresh()) {
            frame.setVisible(true);
        }
    }

    public void showBookings(List<GymClass> classes, String type, int fee) {
        List<GymClass> sorted = new ArrayList<>(classes);
        // sort by start time (the yyyy-MM-dd HH:mm text sorts in date order)
        Collections.sort(sorted, new Comparator<GymClass>() {
            public int compare(GymClass a, GymClass b) {
                return a.getStartTime().compareTo(b.getStartTime());
            }
        });
        model.setRowCount(0);
        for (GymClass c : sorted) {
            model.addRow(new Object[] {c.getClassId(), c.getStartTime(), c.getEndTime(), c.getLevel()});
        }
        membershipLabel.setText("Membership: " + type + " - $" + fee + " / month");
    }

    public void cancelBooking(int classId) {
        boolean result = classHandler.cancelBooking(memberId, classId);
        showResult(result);
        refresh();
    }

    public void showResult(boolean result) {
        if (result) {
            JOptionPane.showMessageDialog(frame, "Booking cancelled.");
        } else {
            JOptionPane.showMessageDialog(frame, "Could not cancel this booking.");
        }
    }

    // loads the member's bookings into the table; returns false if the member is not found
    private boolean refresh() {
        User user = userHandler.getUser(memberId);
        if (user == null) {
            JOptionPane.showMessageDialog(frame, "Member not found: " + memberId,
                    "Error", JOptionPane.ERROR_MESSAGE);
            frame.dispose();
            return false;
        }
        List<Integer> bookings = user.getBookings();
        List<GymClass> classes = classHandler.getBookedClasses(bookings);
        String type = user.getMembershipType();
        int fee = user.getMonthlyFee();
        showBookings(classes, type, fee);
        return true;
    }
}
