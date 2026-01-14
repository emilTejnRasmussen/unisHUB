package HelperMethods;

import java.nio.file.Files;
import java.nio.file.Path;

public class FileNames
{
    public FileNames() {}

    public static String safeFileName(String input) {
        if (input == null) return "Untitled";
        String s = input.trim();
        s = s.replaceAll("[\\\\/:*?\"<>|]", ""); // Windows illegal
        s = s.replaceAll("\\s+", " ").trim();
        if (s.isBlank()) s = "Untitled";
        return s;
    }

    public static Path uniquePath(Path folder, String base, String ext) {
        Path p = folder.resolve(base + ext);
        int i = 2;
        while (Files.exists(p)) {
            p = folder.resolve(base + " (" + i + ")" + ext);
            i++;
        }
        return p;
    }
}
