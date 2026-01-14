package presentation.core;

import domain.Course;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import presentation.controller.CourseController;

import java.io.IOException;
import java.util.Objects;
import java.util.UUID;

public class ViewManager {

    private static ControllerConfigurator configurator;
    private static BorderPane mainLayout;

    public static void init(ControllerConfigurator controllerConfigurator) {
        configurator = controllerConfigurator;
    }

    public static void setInitialView(Stage primaryStage, Views initialView) throws IOException {
        FXMLLoader loader = new FXMLLoader(ViewManager.class.getResource(initialView.getView()));
        mainLayout = loader.load();

        Object controller = loader.getController();
        if (configurator != null) {
            configurator.configure(controller);
        }
        Scene scene = new Scene(mainLayout);

        scene.getStylesheets().add(
                Objects.requireNonNull(ViewManager.class.getResource("/styles/app.css")).toExternalForm()
        );

        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void setView(Views view)
    {
        try
        {
            FXMLLoader loader = new FXMLLoader(ViewManager.class.getResource(view.getView()));
            Parent centerView = loader.load();

            Object controller = loader.getController();
            if (configurator != null) {
                configurator.configure(controller);
            }

            mainLayout.setCenter(centerView);
        } catch (IOException e) {
            Alert error = new Alert(Alert.AlertType.ERROR, "Cannot find view '" + view.getView() + "'.");
            error.show();
        }
    }

    public static void setView(Views view, String argument)
    {
        try
        {
            FXMLLoader loader = new FXMLLoader(ViewManager.class.getResource(view.getView()));
            Parent centerView = loader.load();

            Object controller = loader.getController();
            if (configurator != null) {
                configurator.configure(controller);
            }

            if (controller instanceof SetStringArgument){
                ((SetStringArgument) controller).setArgument(argument);
            }

            mainLayout.setCenter(centerView);
        } catch (IOException e) {
            Alert error = new Alert(Alert.AlertType.ERROR, "Cannot find view '" + view.getView() + "'.");
            error.show();
        }
    }

    public static void setView(Views view, Course course)
    {
        try
        {
            FXMLLoader loader = new FXMLLoader(ViewManager.class.getResource(view.getView()));
            Parent centerView = loader.load();

            Object controller = loader.getController();
            if (configurator != null) {
                configurator.configure(controller);
            }

            if (controller instanceof CourseController ctrl){
                ctrl.setCurrentCourse(course);
            }

            mainLayout.setCenter(centerView);
        } catch (IOException e) {
            Alert error = new Alert(Alert.AlertType.ERROR, "Cannot find view '" + view.getView() + "'.");
            error.show();
        }
    }
}
