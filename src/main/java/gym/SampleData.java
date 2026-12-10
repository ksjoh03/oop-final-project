package gym;

import gym.handler.ClassHandler;
import gym.handler.UserHandler;

public class SampleData {
    public static void seedIfEmpty(ClassHandler classHandler, UserHandler userHandler) {
        if (!userHandler.getUsers().isEmpty() || !classHandler.getClasses().isEmpty()) {
            return;
        }
        userHandler.registerUser("Alex Kim", "Basic");   // gets id m001
        userHandler.registerUser("Sam Lee", "Premium");  // gets id m002

        classHandler.addClass("Yoga", "Kim", "Mon", "18:00", 10, "Standard");
        // same time slot as Yoga, to try the time slot rule
        classHandler.addClass("Spinning", "Lee", "Mon", "18:00", 10, "Standard");
        // Premium with capacity 1, to try the Premium rule and the full-class rule
        classHandler.addClass("Pilates", "Park", "Wed", "07:00", 1, "Premium");
        // two more Standard classes, to try the Basic booking limit of 2
        classHandler.addClass("Boxing", "Choi", "Fri", "19:00", 10, "Standard");
        classHandler.addClass("Zumba", "Jung", "Sat", "10:00", 10, "Standard");
    }
}
