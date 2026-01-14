package presentation.controller;

import domain.Semester;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import presentation.core.AppContext;
import presentation.core.ConfigurableController;
import presentation.core.ViewManager;
import presentation.core.Views;
import presentation.input.SemesterInput;

import java.time.LocalDate;
import java.util.Optional;

public class MainController implements ConfigurableController
{
    @FXML
    private ListView<Semester> semesterList;

    private AppContext ctx;


    public void initialize()
    {
        semesterList.setOnMouseClicked(e -> {
            var cur = semesterList.getSelectionModel().getSelectedItem();
            if (ctx != null && cur != null) {
                ViewManager.setView(Views.SEMESTER, cur.id().toString());
            }
        });

        semesterList.setCellFactory(lv -> new ListCell<>() {
            @Override
            protected void updateItem(Semester s, boolean empty) {
                super.updateItem(s, empty);
                if (empty || s == null) {
                    setText(null);
                } else {
                    setText(s.name() + "\n" + s.startDate() + " → " + s.endDate());
                }
            }
        });
    }

    @Override
    public void configure(AppContext ctx)
    {
        this.ctx = ctx;
        semesterList.setItems(ctx.ui().semesters);
    }

    public void onLogoClicked()
    {
        semesterList.getSelectionModel().clearSelection();
        semesterList.getFocusModel().focus(-1);
        ViewManager.setView(Views.DASHBOARD);
    }

    public void onExit()
    {
        Platform.exit();
    }

    public void onAddSemester()
    {
        var result = showAddSemesterDialog();
        result.ifPresent(input -> {
            ctx.semesters().addSemester(
                    input.name(),
                    input.startDate(),
                    input.endDate());
        });
    }

    public void onRemoveSemester()
    {
        Semester semester = semesterList.getSelectionModel().getSelectedItem();
        if (semester == null) return;

        ctx.semesters().deleteSemester(semester.id());
    }

    private Optional<SemesterInput> showAddSemesterDialog() {
        Dialog<SemesterInput> dialog = new Dialog<>();
        dialog.setTitle("Add Semester");
        dialog.setHeaderText("Enter semester details");

        ButtonType addButtonType = new ButtonType("Add", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(addButtonType, ButtonType.CANCEL);

        TextField nameField = new TextField();
        nameField.setPromptText("e.g. 1. Semester");

        DatePicker startPicker = new DatePicker();
        DatePicker endPicker = new DatePicker();

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(10));

        grid.add(new Label("Name:"), 0, 0);
        grid.add(nameField, 1, 0);

        grid.add(new Label("Start date:"), 0, 1);
        grid.add(startPicker, 1, 1);

        grid.add(new Label("End date:"), 0, 2);
        grid.add(endPicker, 1, 2);

        dialog.getDialogPane().setContent(grid);

        // Disable Add until valid
        Node addButton = dialog.getDialogPane().lookupButton(addButtonType);
        addButton.setDisable(true);

        Runnable validate = () -> {
            boolean ok = !nameField.getText().trim().isEmpty()
                    && startPicker.getValue() != null
                    && endPicker.getValue() != null
                    && !endPicker.getValue().isBefore(startPicker.getValue());
            addButton.setDisable(!ok);
        };

        nameField.textProperty().addListener((_, _, _) -> validate.run());
        startPicker.valueProperty().addListener((_, _, _) -> validate.run());
        endPicker.valueProperty().addListener((_, _, _) -> validate.run());

        dialog.setResultConverter(btn -> {
            if (btn == addButtonType) {
                return new SemesterInput(
                        nameField.getText().trim(),
                        startPicker.getValue(),
                        endPicker.getValue()
                );
            }
            return null;
        });

        return dialog.showAndWait();
    }

}
