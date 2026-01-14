package services;

import presentation.core.UiState;
import state.AppState;

public class NoteService
{
    private final AppState state;

    public NoteService(AppState state, UiState ui){
        this.state = state;
    }
}
