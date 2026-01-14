package presentation.controller;

import domain.Semester;
import javafx.event.ActionEvent;
import presentation.core.AppContext;
import presentation.core.ConfigurableController;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public class DashboardController implements ConfigurableController
{
    private AppContext ctx;

    public void initialize() {

    }

    @Override
    public void configure(AppContext ctx)
    {
        this.ctx = ctx;
    }

    public void onAddSemester()
    {

    }

    public void onRemoveSemester()
    {

    }

    public void onAddTestData() {
        // 1) Create 7 semesters
        // Pick any reasonable timeline; this is just test data.
        LocalDate start = LocalDate.of(2024, 9, 1);

        for (int i = 1; i <= 7; i++) {
            LocalDate s = start.plusMonths((long) (i - 1) * 6);
            LocalDate e = s.plusMonths(5).withDayOfMonth(28); // roughly a 6-month semester window

            ctx.semesters().addSemester(i + ". Semester", s, e);
        }

        // 2) Course templates (name = full name, longName = code)
        // Feel free to adjust these to match your real curriculum.
        record CourseTemplate(String name, String code, String ects) {}

        List<CourseTemplate> templates = List.of(
                new CourseTemplate("Matematik for softwareingeniører", "TS-MSE1", "10"),
                new CourseTemplate("Programmering 1", "TS-PROG1", "10"),
                new CourseTemplate("Objektorienteret programmering", "TS-OOP1", "10"),
                new CourseTemplate("Diskret matematik", "TS-DMAT1", "5"),
                new CourseTemplate("Databaser", "TS-DB1", "10"),
                new CourseTemplate("Operativsystemer", "TS-OS1", "5"),
                new CourseTemplate("Netværk og sikkerhed", "TS-NET1", "5"),
                new CourseTemplate("Algoritmer og datastrukturer", "TS-ALGO1", "10"),
                new CourseTemplate("Systemudvikling", "TS-SYS1", "10"),
                new CourseTemplate("Softwarearkitektur", "TS-ARCH1", "5"),
                new CourseTemplate("Test og kvalitetssikring", "TS-TEST1", "5"),
                new CourseTemplate("Projekt", "TS-PROJ1", "15")
        );

        // 3) Get all semesters and add 3–5 courses to each
        List<Semester> semesters = ctx.semesters().getAll();

        int templateIndex = 0;
        for (Semester sem : semesters) {
            int count = ThreadLocalRandom.current().nextInt(3, 6); // 3..5

            for (int j = 0; j < count; j++) {
                CourseTemplate t = templates.get(templateIndex % templates.size());

                // Optional: make codes unique across semesters by appending "-Sx"
                String code = t.code() + "-S" + sem.name().split("\\.")[0];

                ctx.courses().addCourse(
                        sem.id(),
                        t.name(),
                        code,
                        t.ects()
                );

                templateIndex++;
            }
        }
    }

}
