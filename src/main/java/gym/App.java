package gym;

import gym.gui.MainGUI;
import gym.handler.ClassHandler;
import gym.handler.UserHandler;
import gym.io.FileManager;

public class App {
    public static void main(String[] args) {
        FileManager fm = new FileManager("data");
        UserHandler userHandler = new UserHandler(fm);
        ClassHandler classHandler = new ClassHandler(fm, userHandler);
        SampleData.seedIfEmpty(classHandler, userHandler);
        new MainGUI(classHandler, userHandler);
    }
}
