package presentation.core;

public enum Views
{
    MAIN("Main"),
    DASHBOARD("Dashboard"),
    SEMESTER("Semester"),
    COURSE("Course");

    private final String view;

    Views( String view) {
        this.view = view;
    }

    public String getView(){
        return "/fxml/" + view + ".fxml";
    }
}
