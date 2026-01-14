package state;

import domain.*;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public final class AppState implements Serializable
{
    private final List<Semester> semesters = new ArrayList<>();
    private final List<Course> courses = new ArrayList<>();
    private final List<Task> tasks = new ArrayList<>();
    private final List<Note> notes = new ArrayList<>();

    public List<Semester> getSemesters() { return semesters; }
    public List<Course> getCourses() { return courses; }
    public List<Task> getTasks() { return tasks; }
    public List<Note> getNotes() { return notes; }
}