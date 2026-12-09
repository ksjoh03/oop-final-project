package gym.model;

import java.io.Serializable;

public class GymClass implements Serializable {
    private static final long serialVersionUID = 1L;

    private static int nextId = 1;

    private final int classId;
    private final String startTime; // "yyyy-MM-dd HH:mm"
    private final String endTime;   // "yyyy-MM-dd HH:mm"
    private final int size;
    private final String level;
    private int bookedCount;

    public GymClass(String startTime, String endTime, int size, String level) {
        this.classId = nextId++;
        this.startTime = startTime;
        this.endTime = endTime;
        this.size = size;
        this.level = level;
    }

    public static void setNextId(int id) {
        nextId = id;
    }

    public boolean isFull() {
        return bookedCount >= size;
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

    public String getStartTime() {
        return startTime;
    }

    public String getEndTime() {
        return endTime;
    }

    public int getSize() {
        return size;
    }

    public String getLevel() {
        return level;
    }

    public int getBookedCount() {
        return bookedCount;
    }
}
