package services;

import presentation.core.UiState;
import state.AppState;

public class NoteService
{
    private final AppState state;
    private final UiState ui;

    public NoteService(AppState state, UiState ui){
        this.state = state;
        this.ui = ui;
    }

    public void addNote() {

    }
}
