import javafx.application.Application;
import javafx.stage.Stage;
import persistence.FileStorage;
import presentation.core.*;
import services.*;
import state.AppState;

import java.io.IOException;
import java.nio.file.Path;

public class runApp extends Application
{
    @Override
    public void start(Stage primaryStage) throws Exception
    {
        Path appDir = Path.of(System.getProperty("user.home"), "uniHUB");
        FileStorage storage = new FileStorage(appDir);

        AppState state = storage.loadOrNew();

        UiState ui = new UiState();
        ui.semesters.setAll(state.getSemesters());
        ui.courses.setAll(state.getCourses());
        ui.tasks.setAll(state.getTasks());
        ui.notes.setAll(state.getNotes());

        AppContext ctx = new AppContext(
                state,
                ui,
                new CourseService(state, ui),
                new TaskService(state, ui),
                new NoteService(state, ui),
                new SemesterService(state, ui),
                new PersistenceService(storage, state)
                );

        ViewManager.init(new ControllerConfigurator(ctx));
        ViewManager.setInitialView(primaryStage, Views.MAIN);
        ViewManager.setView(Views.DASHBOARD);

        primaryStage.setOnCloseRequest(e -> {
            try { storage.save(state); }
            catch (IOException ex) { ex.printStackTrace(); }
        });
    }
}
