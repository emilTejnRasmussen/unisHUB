package HelperMethods;

import java.nio.file.Path;
import java.nio.file.Paths;

public final class UniHubPaths
{
    private UniHubPaths() {}

    public static Path root() {
        return Paths.get(System.getProperty("user.home"), "uniHUB");
    }
}
