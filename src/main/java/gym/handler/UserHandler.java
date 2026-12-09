package gym.handler;

import gym.io.FileManager;
import gym.model.User;
import java.util.ArrayList;
import java.util.List;

public class UserHandler {
    private static final String FILE = "users.dat";

    private final FileManager fm;
    private final List<User> users;

    public UserHandler(FileManager fm) {
        this.fm = fm;
        this.users = fm.read(FILE);
    }

    public boolean registerUser(String name, String id, String tier) {
        // "admin" is reserved for the administrator login
        if (name == null || name.isBlank() || id == null || id.isBlank() || getUser(id) != null
                || id.equals("admin")) {
            return false;
        }
        User user;
        try {
            user = new User(name, id, tier);
        } catch (IllegalArgumentException e) {
            return false;
        }
        addToList(user);
        saveUsers();
        return true;
    }

    public List<User> getUsers() {
        return new ArrayList<>(users);
    }

    public User getUser(String memberId) {
        for (User user : users) {
            if (user.getMemberId().equals(memberId)) {
                return user;
            }
        }
        return null;
    }

    public void cancelBookings(int classId) {
        for (User user : users) {
            user.removeBooking(classId);
        }
        saveUsers();
    }

    public void saveUsers() {
        fm.save(FILE, users);
    }

    private void addToList(User user) {
        users.add(user);
    }
}
