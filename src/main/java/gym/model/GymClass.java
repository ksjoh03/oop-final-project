package gym.model;

import java.io.Serializable;

public class GymClass implements Serializable {
    private static final long serialVersionUID = 1L;

    private static int nextId = 1;

    private final int classId;
    private final String name;
    private final String trainer;
    private final String timeSlot; // weekly slot, for example "Mon 18:00"
    private final int capacity;
    private final String level;    // "Standard" or "Premium"
    private int bookedCount;

    public GymClass(String name, String trainer, String timeSlot, int capacity, String level) {
        this.classId = nextId++;
        this.name = name;
        this.trainer = trainer;
        this.timeSlot = timeSlot;
        this.capacity = capacity;
        this.level = level;
    }

    public static void setNextId(int id) {
        nextId = id;
    }

    public boolean isFull() {
        return bookedCount >= capacity;
    }

    public void incrementCount() {
        bookedCount++;
    }

    public void decrementCount() {
        if (bookedCount > 0) {
            bookedCount--;
        }
    }

    public int getClassId() {
        return classId;
    }

    public String getName() {
        return name;
    }

    public String getTrainer() {
        return trainer;
    }

    public String getTimeSlot() {
        return timeSlot;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getLevel() {
        return level;
    }

    public int getBookedCount() {
        return bookedCount;
    }
}
