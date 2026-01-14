package persistence;

import state.AppState;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileStorage
{
    private final Path filePath;

    public FileStorage(Path appDir) {
        this.filePath = appDir.resolve("appstate.dat");
    }

    public AppState loadOrNew() {
        try
        {
            Files.createDirectories(filePath.getParent());
            if (!Files.exists(filePath)) return new AppState();
            try (ObjectInputStream inputStream = new ObjectInputStream( new BufferedInputStream(Files.newInputStream(filePath)))) {
                Object obj = inputStream.readObject();
                return (AppState) obj;
            }
        } catch (Exception e) {
            e.printStackTrace();
            return new AppState();
        }
    }

    public void save(AppState state) throws IOException
    {
        Files.createDirectories(filePath.getParent());

        try(ObjectOutputStream outputStream = new ObjectOutputStream(new BufferedOutputStream(Files.newOutputStream(filePath))))
        {
            outputStream.writeObject(state);
        }
    }
}
