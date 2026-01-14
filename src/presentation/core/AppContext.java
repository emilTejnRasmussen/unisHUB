package presentation.core;

import services.*;
import state.AppState;

public record AppContext(
        AppState state,
        UiState ui,
        CourseService courses,
        TaskService tasks,
        NoteService notes,
        SemesterService semesters,
        PersistenceService persistence
) {}