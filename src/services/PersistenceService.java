package services;

import persistence.FileStorage;
import state.AppState;

import java.io.IOException;

public final class PersistenceService {
    private final FileStorage storage;
    private final AppState state;

    public PersistenceService(FileStorage storage, AppState state) {
        this.storage = storage;
        this.state = state;
    }

    public void save() {
        try {
            storage.save(state);
        } catch (IOException e) {
            e.printStackTrace();
            // TODO: show alert dialog
        }
    }
}