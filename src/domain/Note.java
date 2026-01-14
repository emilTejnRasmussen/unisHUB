package domain;

import java.io.Serializable;
import java.nio.file.Path;
import java.time.Instant;
import java.util.UUID;

public record Note(
        UUID id,
        UUID courseId,
        String title,
        String topic,
        String description,
        String filePath,
        Instant lastEdited
) implements Serializable
{
}
