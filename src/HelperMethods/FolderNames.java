package HelperMethods;

import java.util.UUID;

public class FolderNames
{
    private FolderNames() {}

    public static String safe(String name) {
        if (name == null) return "untitled";
        String s = name.trim().toLowerCase();
        // keep letters, numbers, dash, underscore, space
        s = s.replaceAll("[^a-z0-9 _-]", "");
        s = s.replaceAll("\\s+", "-");
        s = s.replaceAll("-{2,}", "-");
        if (s.isBlank()) s = "untitled";
        return s;
    }

    public static String withIdSuffix(String baseName, UUID id) {
        String suffix = id.toString().substring(0, 8);
        return safe(baseName) + "__" + suffix;
    }
}
