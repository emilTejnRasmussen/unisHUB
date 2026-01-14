package presentation.input;

import java.nio.file.Path;

public record CourseInput(
        String name,
        String longName,
        String ects,
        Path folderPath
) {}
