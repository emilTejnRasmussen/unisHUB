package presentation.core;

import domain.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public final class UiState {

    public final ObservableList<Semester> semesters =
            FXCollections.observableArrayList();

    public final ObservableList<Course> courses =
            FXCollections.observableArrayList();

    public final ObservableList<Task> tasks =
            FXCollections.observableArrayList();

    public final ObservableList<Note> notes =
            FXCollections.observableArrayList();
}