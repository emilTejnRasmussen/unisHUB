package presentation.controller;

import domain.Course;
import domain.Semester;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.DirectoryChooser;
import presentation.core.AppContext;
import presentation.core.ConfigurableController;
import presentation.core.SetStringArgument;
import presentation.input.CourseInput;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class SemesterController implements ConfigurableController, SetStringArgument
{
    @FXML
    private ScrollPane scrollPane;
    @FXML
    private FlowPane flowPane;
    @FXML
    private Label semesterNameLbl;

    private AppContext ctx;
    private UUID semesterID;
    private List<Course> courses;
    private final ObjectProperty<Course> selectedCourse = new SimpleObjectProperty<>();
    private final List<CourseCardController> cardControllers = new ArrayList<>();


    public void initialize()
    {
        flowPane.prefWrapLengthProperty().bind(
                scrollPane.widthProperty().subtract(20)
        );
    }

    @Override
    public void configure(AppContext ctx)
    {
        this.ctx = ctx;
    }

    @Override
    public void setArgument(String argument)
    {
        semesterID = UUID.fromString(argument);
        Semester semester = ctx.semesters().getSemesterById(semesterID); // Set this controllers semester

        semesterNameLbl.setText(semester.name());

        courses = ctx.courses().getCoursesForSemester(semesterID);
        refreshCards();
    }

    private void refreshCards()
    {
        flowPane.getChildren().clear();
        cardControllers.clear();

        courses.forEach(c -> {
            try
            {
                FXMLLoader loader = new FXMLLoader(SemesterController.class.getResource("/fxml/CourseCard.fxml"));
                VBox card = loader.load();
                var ctrl = loader.getController();

                if (ctrl instanceof CourseCardController cardCtrl) {
                    cardCtrl.populateCard(c);
                    cardCtrl.setOnSelected(this::selectCourse);
                    cardControllers.add(cardCtrl);
                }

                flowPane.getChildren().add(card);

            } catch (IOException e)
            {
                throw new RuntimeException("Failed to load card for course " + c.id(), e);
            }
        });

        updateSelectionHighlight();
    }

    private void selectCourse(Course course) {
        selectedCourse.set(course);
        updateSelectionHighlight();
    }

    private void updateSelectionHighlight() {
        UUID selId = selectedCourse.get() == null ? null : selectedCourse.get().id();
        for (CourseCardController cc : cardControllers) {
            cc.setSelected(selId != null && selId.equals(cc.getCourseId()));
        }
    }

    public void onAddCourse()
    {
        var result = showAddCourseDialog();
        result.ifPresent(input -> {
            ctx.courses().addCourse(
                    semesterID,
                    input.name(),
                    input.longName(),
                    input.ects(),
                    input.folderPath()
            );
        });

        courses = ctx.courses().getCoursesForSemester(semesterID);
        refreshCards();
    }

    public void onDeleteCourse()
    {
        Course sel = selectedCourse.get();
        if (sel == null) return;

        ctx.courses().deleteCourse(sel.id());

        courses = ctx.courses().getCoursesForSemester(semesterID);
        selectedCourse.set(null);
        refreshCards();
    }

    public void onUpdateCourse()
    {

    }

    private Optional<CourseInput> showAddCourseDialog()
    {
        Dialog<CourseInput> dialog = new Dialog<>();
        dialog.setTitle("Add Course");
        dialog.setHeaderText("Enter course details");

        ButtonType addButtonType = new ButtonType("Add", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(addButtonType, ButtonType.CANCEL);

        TextField nameField = new TextField();
        nameField.setPromptText("e.g. Prog 2");

        TextField longNameField = new TextField();
        longNameField.setPromptText("e.g. Object-Oriented Programming");

        TextField ectsField = new TextField();
        ectsField.setPromptText("e.g. 10");

        TextField folderField = new TextField();
        folderField.setEditable(false);

        Button browseButton = new Button("Browse...");
        DirectoryChooser chooser = new DirectoryChooser();

        browseButton.setOnAction(e -> {
            var dir = chooser.showDialog(dialog.getOwner());
            if (dir != null)
            {
                folderField.setText(dir.getAbsolutePath());
            }
        });

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(10));

        grid.add(new Label("Short name:"), 0, 0);
        grid.add(nameField, 1, 0);

        grid.add(new Label("Full name:"), 0, 1);
        grid.add(longNameField, 1, 1);

        grid.add(new Label("ECTS:"), 0, 2);
        grid.add(ectsField, 1, 2);

        grid.add(new Label("Folder:"), 0, 3);
        grid.add(folderField, 1, 3);
        grid.add(browseButton, 2, 3);

        dialog.getDialogPane().setContent(grid);

        // Disable Add until valid
        Node addButton = dialog.getDialogPane().lookupButton(addButtonType);
        addButton.setDisable(true);

        Runnable validate = () -> {
            boolean ectsValid = ectsField.getText().matches("\\d+(\\.\\d+)?");

            boolean ok = !nameField.getText().trim().isEmpty()
                    && ectsValid;

            addButton.setDisable(!ok);
        };

        nameField.textProperty().addListener((_, _, _) -> validate.run());
        ectsField.textProperty().addListener((_, _, _) -> validate.run());

        dialog.setResultConverter(btn -> {
            if (btn == addButtonType)
            {
                Path folder = folderField.getText().isBlank()
                        ? null
                        : Path.of(folderField.getText());

                return new CourseInput(
                        nameField.getText().trim(),
                        longNameField.getText().trim(),
                        ectsField.getText().trim(),
                        folder
                );
            }
            return null;
        });

        return dialog.showAndWait();
    }
}
