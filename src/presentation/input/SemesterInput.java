package presentation.input;

import java.time.LocalDate;

public record SemesterInput(String name, LocalDate startDate, LocalDate endDate)
{
}
