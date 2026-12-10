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

    // returns the new member id, or null if the member could not be registered
    public String registerUser(String name, String tier) {
        if (name == null || name.isBlank()) {
            return null;
        }
        String id = generateMemberId();
        User user;
        try {
            user = new User(name, id, tier);
        } catch (IllegalArgumentException e) {
            return null;
        }
        addToList(user);
        saveUsers();
        return id;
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

    // gives the next free id: m001, m002, m003, ...
    private String generateMemberId() {
        int number = users.size() + 1;
        String id = "m" + String.format("%03d", number);
        while (getUser(id) != null) {
            number++;
            id = "m" + String.format("%03d", number);
        }
        return id;
    }
}
