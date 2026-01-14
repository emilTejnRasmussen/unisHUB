package domain;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.UUID;

public record Semester(
        UUID id,
        String name,
        LocalDate startDate,
        LocalDate endDate
) implements Serializable
{
}
