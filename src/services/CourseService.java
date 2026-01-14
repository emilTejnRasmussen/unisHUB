package services;

import HelperMethods.FolderNames;
import domain.Course;
import domain.Semester;
import presentation.core.UiState;
import state.AppState;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.UUID;

public class CourseService
{
    private final AppState state;
    private final UiState ui;

    public CourseService(AppState state, UiState ui)
    {
        this.state = state;
        this.ui = ui;
    }

    public List<Course> getCoursesForSemester(UUID semesterId)
    {
        return state.getCourses().stream()
                .filter(c -> c.semesterId().equals(semesterId))
                .toList();
    }

    public void addCourse(UUID semesterId, String name, String longName, String ects, Path folderPath)
    {
        UUID id = UUID.randomUUID();
        Semester semester = state.getSemesters().stream()
                .filter(s -> s.id().equals(semesterId))
                .findFirst()
                .orElseThrow(IllegalArgumentException::new);

        Path semesterFolder = Path.of(semester.semesterFolder());
        Path coursesFolder = semesterFolder.resolve("courses");
        String folderName = FolderNames.withIdSuffix(longName, id);
        Path courseFolder = coursesFolder.resolve(folderName);

        try {
            Files.createDirectories(courseFolder);
        } catch (IOException e) {
            throw new RuntimeException("Could not create course folder: " + courseFolder, e);
        }

        Course c = new Course(UUID.randomUUID(), semesterId, name, longName, ects, courseFolder.toString());
        state.getCourses().add(c);
        ui.courses.add(c);
    }

    public void deleteCourse(UUID courseId) {
        state.getCourses().removeIf(c -> c.id().equals(courseId));
        ui.semesters.removeIf(c -> c.id().equals(courseId));
    }
}
