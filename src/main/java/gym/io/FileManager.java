package gym.io;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;

public class FileManager {
    private final String folder;

    public FileManager(String folder) {
        this.folder = folder;
    }

    public void save(String fileName, List list) {
        try {
            new File(folder).mkdirs();
            ObjectOutputStream os = new ObjectOutputStream(new FileOutputStream(new File(folder, fileName)));
            os.writeObject(new ArrayList<>(list));
            os.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public List read(String fileName) {
        File file = new File(folder, fileName);
        List list = new ArrayList<>();
        if (!file.exists()) {
            return list;
        }
        try {
            ObjectInputStream is = new ObjectInputStream(new FileInputStream(file));
            list = (List) is.readObject();
            is.close();
        } catch (Exception e) {
            System.out.println(e);
        }
        return list;
    }
}
