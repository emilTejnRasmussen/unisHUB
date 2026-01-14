package services;

import domain.Course;
import presentation.core.UiState;
import state.AppState;

import java.nio.file.Path;
import java.util.List;
import java.util.UUID;

public class CourseService
{
    private final AppState state;
    private UiState ui;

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
        Course c = new Course(UUID.randomUUID(), semesterId, name, longName, ects, folderPath);
        state.getCourses().add(c);
        ui.courses.add(c);
    }

    public void deleteCourse(UUID courseId) {
        state.getCourses().removeIf(c -> c.id().equals(courseId));
        ui.semesters.removeIf(c -> c.id().equals(courseId));
    }
}
