package presentation.controller;

import domain.Course;
import domain.Note;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import presentation.core.AppContext;
import presentation.core.ConfigurableController;
import presentation.input.NoteInput;

import java.util.Optional;

public class CourseController implements ConfigurableController
{
    @FXML
    private ListView<Note> notesList;
    @FXML
    private Label courseNameLbl;

    private AppContext ctx;
    private Course course;

    public void initialize() {

    }

    @Override
    public void configure(AppContext ctx)
    {
        this.ctx = ctx;
    }

    public void setCurrentCourse(Course course){
        this.course = course;
        courseNameLbl.setText(course.name());
        notesList.setItems(ctx.ui().notes);
    }

    public void onNewNote()
    {
        var result = showAddNoteDialog();
        result.ifPresent(input -> {
            ctx.notes().createNote(
                    course.id(),
                    input.title(),
                    input.topic(),
                    input.description()
            );
        });
    }

    public void onOpenNote()
    {
    }

    public void onRevealNoteFolder()
    {
    }

    public void onDeleteNote()
    {
    }

    private Optional<NoteInput> showAddNoteDialog() {
        Dialog<NoteInput> dialog = new Dialog<>();
        dialog.setTitle("New Note");
        dialog.setHeaderText("Create a note");

        ButtonType addButtonType = new ButtonType("Create", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(addButtonType, ButtonType.CANCEL);

        TextField titleField = new TextField();
        titleField.setPromptText("Title");

        TextField topicField = new TextField();
        topicField.setPromptText("Topic (optional)");

        TextArea descArea = new TextArea();
        descArea.setPromptText("Description (optional)");
        descArea.setPrefRowCount(4);

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(10));

        grid.add(new Label("Title:"), 0, 0);
        grid.add(titleField, 1, 0);

        grid.add(new Label("Topic:"), 0, 1);
        grid.add(topicField, 1, 1);

        grid.add(new Label("Description:"), 0, 2);
        grid.add(descArea, 1, 2);

        dialog.getDialogPane().setContent(grid);

        Node createButton = dialog.getDialogPane().lookupButton(addButtonType);
        createButton.setDisable(true);

        titleField.textProperty().addListener((_, _, _) -> {
            createButton.setDisable(titleField.getText().trim().isEmpty());
        });

        dialog.setResultConverter(btn -> {
            if (btn == addButtonType) {
                return new NoteInput(
                        titleField.getText().trim(),
                        topicField.getText().trim(),
                        descArea.getText().trim()
                );
            }
            return null;
        });

        return dialog.showAndWait();
    }

}
