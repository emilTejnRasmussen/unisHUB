package presentation.controller;

import domain.Course;
import javafx.css.PseudoClass;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import presentation.core.AppContext;
import presentation.core.ConfigurableController;
import presentation.core.SetStringArgument;

import java.util.UUID;
import java.util.function.Consumer;

public class CourseCardController
{
    @FXML
    private VBox cardRoot;
    @FXML
    private Label courseNameLbl;
    @FXML
    private Label longCourseNameLbl;
    @FXML
    private Label ECTSValueLbl;

    private Course course;
    private Consumer<Course> onSelected;

    public void populateCard(Course course) {
        courseNameLbl.setText(course.name());
        ECTSValueLbl.setText(course.ects());
        longCourseNameLbl.setText(course.longName());
        applyCourseColor(course.id().toString());
        this.course = course;

        cardRoot.setOnMouseClicked(e -> {
            if (onSelected != null) onSelected.accept(course);
        });
    }

    public void setOnSelected(Consumer<Course> onSelected) {
        this.onSelected = onSelected;
    }

    public void setSelected(boolean selected) {
        cardRoot.pseudoClassStateChanged(PseudoClass.getPseudoClass("selected"), selected);
    }

    private void applyCourseColor(String key) {
        int hue = Math.floorMod(key.hashCode(), 360);

        // Base pastel color
        Color base = Color.hsb(hue, 0.35, 0.95);

        // Slightly darker border color
        Color border = Color.hsb(hue, 0.45, 0.75);

        // Convert to CSS rgba / rgb
        String bgCss = String.format(
                "rgba(%d,%d,%d,0.85)",
                (int)(base.getRed() * 255),
                (int)(base.getGreen() * 255),
                (int)(base.getBlue() * 255)
        );

        String borderCss = String.format(
                "rgb(%d,%d,%d)",
                (int)(border.getRed() * 255),
                (int)(border.getGreen() * 255),
                (int)(border.getBlue() * 255)
        );

        cardRoot.setStyle(
                "-fx-background-color: " + bgCss + ";" +
                        "-fx-background-radius: 10;" +
                        "-fx-border-color: " + borderCss + ";" +
                        "-fx-border-width: 1.5;" +
                        "-fx-border-radius: 10;" +
                        "-fx-padding: 12;"
        );
    }

    public void onSeeCourseInfo()
    {
        System.out.println("See card info: " + course);
    }
    public UUID getCourseId() { return course.id(); }

}
