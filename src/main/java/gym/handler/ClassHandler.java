package gym.handler;

import gym.io.FileManager;
import gym.model.GymClass;
import gym.model.User;
import java.util.ArrayList;
import java.util.List;

public class ClassHandler {
    private static final String FILE = "classes.dat";

    private final FileManager fm;
    private final UserHandler uh;
    private final List<GymClass> classes;

    public ClassHandler(FileManager fm, UserHandler uh) {
        this.fm = fm;
        this.uh = uh;
        this.classes = fm.read(FILE);

        // new classes continue after the highest id saved in the file
        int maxId = 0;
        for (GymClass gymClass : classes) {
            if (gymClass.getClassId() > maxId) {
                maxId = gymClass.getClassId();
            }
        }
        GymClass.setNextId(maxId + 1);
    }

    public List<GymClass> getClasses() {
        return new ArrayList<>(classes);
    }

    public List<GymClass> getBookedClasses(List<Integer> bookings) {
        List<GymClass> booked = new ArrayList<>();
        for (int classId : bookings) {
            GymClass gymClass = findClass(classId);
            if (gymClass != null) {
                booked.add(gymClass);
            }
        }
        return booked;
    }

    public boolean addClass(String name, String trainer, String day, String time, int capacity, String level) {
        if (name == null || name.isBlank() || trainer == null || trainer.isBlank() || capacity <= 0) {
            return false;
        }
        if (!level.equals("Standard") && !level.equals("Premium")) {
            return false;
        }
        String timeSlot = day + " " + time; // for example "Mon 18:00"
        addToList(new GymClass(name, trainer, timeSlot, capacity, level));
        fm.save(FILE, classes);
        return true;
    }

    public List<GymClass> removeClass(int classId) {
        removeFromList(classId);
        uh.cancelBookings(classId);
        fm.save(FILE, classes);
        return getClasses();
    }

    public boolean bookClass(String memberId, int classId) {
        User user = uh.getUser(memberId);
        GymClass gymClass = findClass(classId);
        if (user == null || gymClass == null || checkConflict(user, gymClass)
                || gymClass.isFull() || !user.canBook(gymClass)) {
            return false;
        }
        gymClass.incrementCount();
        user.addBooking(classId);
        uh.saveUsers();
        fm.save(FILE, classes);
        return true;
    }

    public boolean cancelBooking(String memberId, int classId) {
        User user = uh.getUser(memberId);
        GymClass gymClass = findClass(classId);
        if (user == null || gymClass == null || !user.getBookings().contains(classId)) {
            return false;
        }
        user.removeBooking(classId);
        uh.saveUsers();
        gymClass.decrementCount();
        fm.save(FILE, classes);
        return true;
    }

    private GymClass findClass(int classId) {
        for (GymClass gymClass : classes) {
            if (gymClass.getClassId() == classId) {
                return gymClass;
            }
        }
        return null;
    }

    private void addToList(GymClass gymClass) {
        classes.add(gymClass);
    }

    private void removeFromList(int classId) {
        for (int i = 0; i < classes.size(); i++) {
            if (classes.get(i).getClassId() == classId) {
                classes.remove(i);
                return;
            }
        }
    }

    // true if the member already has a booking in the same weekly time slot
    private boolean checkConflict(User user, GymClass gymClass) {
        for (GymClass other : getBookedClasses(user.getBookings())) {
            if (other.getTimeSlot().equals(gymClass.getTimeSlot())) {
                return true;
            }
        }
        return false;
    }
}
