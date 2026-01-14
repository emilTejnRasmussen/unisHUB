package services;


import HelperMethods.FolderNames;
import HelperMethods.UniHubPaths;
import domain.Semester;
import presentation.core.UiState;
import state.AppState;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public final class SemesterService {
    private final AppState state;
    private final UiState ui;

    public SemesterService(AppState state, UiState ui) {
        this.state = state;
        this.ui = ui;
    }

    public void addSemester(String name, LocalDate start, LocalDate end) {
        UUID id = UUID.randomUUID();

        Path semesterRoot = UniHubPaths.root().resolve("semesters");
        String semesterFolderName = FolderNames.withIdSuffix(name, id);
        Path semesterFolder = semesterRoot.resolve(semesterFolderName);

        try {
            Files.createDirectories(semesterFolder);
            Files.createDirectories(semesterFolder.resolve("courses"));
        } catch (IOException e) {
            throw new RuntimeException("Could not create semester folder: " + semesterFolder, e);
        }

        Semester s = new Semester(UUID.randomUUID(), name, start, end, semesterFolder.toString());
        state.getSemesters().add(s);
        ui.semesters.add(s);
    }

    public void deleteSemester(UUID semesterId) {
        state.getSemesters().removeIf(s -> s.id().equals(semesterId));
        ui.semesters.removeIf(s -> s.id().equals(semesterId));
    }

    public List<Semester> getAll()
    {
        return state.getSemesters();
    }

    public Semester getSemesterById(UUID semesterId) {
        return state.getSemesters().stream()
                .filter(s -> s.id().equals(semesterId))
                .findFirst()
                .orElseThrow(() ->
                        new IllegalArgumentException("No semester found with id: " + semesterId));
    }
}