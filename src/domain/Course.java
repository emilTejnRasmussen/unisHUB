package domain;

import java.io.Serializable;
import java.nio.file.Path;
import java.util.UUID;

public record Course(
        UUID id,
        UUID semesterId,
        String name,
        String longName,
        String ects,
        String folderPath
) implements Serializable
{
}
