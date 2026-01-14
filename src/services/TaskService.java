package services;

import presentation.core.UiState;
import state.AppState;

public class TaskService
{
    private final AppState state;

    public TaskService(AppState state, UiState ui){
        this.state = state;
    }
}
