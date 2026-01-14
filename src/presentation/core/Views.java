package presentation.core;

public enum Views
{
    MAIN("main"),
    DASHBOARD("dashboard"),
    SEMESTER("semester");

    private final String view;

    Views( String view) {
        this.view = view;
    }

    public String getView(){
        return "/fxml/" + view + ".fxml";
    }
}
