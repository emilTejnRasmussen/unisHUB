package domain;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.UUID;

public record Task(
        UUID id,
        UUID courseId,
        String title,
        String topic,
        LocalDate dueDate,
        boolean done
) implements Serializable
{
}
