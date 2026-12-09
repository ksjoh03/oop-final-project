package gym;

import gym.handler.ClassHandler;
import gym.handler.UserHandler;
import java.time.LocalDate;

public class SampleData {
    public static void seedIfEmpty(ClassHandler classHandler, UserHandler userHandler) {
        if (!userHandler.getUsers().isEmpty() || !classHandler.getClasses().isEmpty()) {
            return;
        }
        userHandler.registerUser("Alex Kim", "m001", "Basic");
        userHandler.registerUser("Sam Lee", "m002", "Plus");

        // relative to today, so the classes are always in the future
        LocalDate tomorrow = LocalDate.now().plusDays(1);
        LocalDate dayAfter = tomorrow.plusDays(1);
        classHandler.addClass(tomorrow + " 10:00", tomorrow + " 11:00", 10, "Beginner");
        // overlaps the class above, to try the conflict rule
        classHandler.addClass(tomorrow + " 10:30", tomorrow + " 11:30", 10, "Intermediate");
        // size 1, to try the full-class rule
        classHandler.addClass(dayAfter + " 18:00", dayAfter + " 19:00", 1, "Advanced");
    }
}
