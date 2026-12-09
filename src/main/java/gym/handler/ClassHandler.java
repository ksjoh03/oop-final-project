package gym.handler;

import gym.io.FileManager;
import gym.model.GymClass;
import gym.model.User;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class ClassHandler {
    private static final String FILE = "classes.dat";
    private static final DateTimeFormatter TIME_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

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

    public boolean addClass(String startTime, String endTime, int size, String level) {
        if (startTime == null || endTime == null || size <= 0 || level == null || level.isBlank()) {
            return false;
        }
        try {
            if (!parse(endTime).isAfter(parse(startTime))) {
                return false;
            }
        } catch (Exception e) {
            // the time was not in yyyy-MM-dd HH:mm format
            return false;
        }
        addToList(new GymClass(startTime, endTime, size, level));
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
        if (user == null || gymClass == null || gymClass.isFull()
                || !user.canBook(gymClass) || checkConflict(user, gymClass)) {
            return false;
        }
        gymClass.incrementCount();
        user.addBooking(classId);
        fm.save(FILE, classes);
        uh.saveUsers();
        return true;
    }

    public boolean cancelBooking(String memberId, int classId) {
        User user = uh.getUser(memberId);
        GymClass gymClass = findClass(classId);
        if (user == null || gymClass == null || !user.getBookings().contains(classId)) {
            return false;
        }
        user.removeBooking(classId);
        gymClass.decrementCount();
        fm.save(FILE, classes);
        uh.saveUsers();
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

    private boolean checkConflict(User user, GymClass gymClass) {
        LocalDateTime start = parse(gymClass.getStartTime());
        LocalDateTime end = parse(gymClass.getEndTime());
        for (GymClass other : getBookedClasses(user.getBookings())) {
            LocalDateTime otherStart = parse(other.getStartTime());
            LocalDateTime otherEnd = parse(other.getEndTime());
            // two classes overlap if each one starts before the other ends
            if (start.isBefore(otherEnd) && otherStart.isBefore(end)) {
                return true;
            }
        }
        return false;
    }

    private LocalDateTime parse(String time) {
        return LocalDateTime.parse(time, TIME_FORMAT);
    }
}
