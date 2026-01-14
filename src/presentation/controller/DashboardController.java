package presentation.controller;

import javafx.event.ActionEvent;
import presentation.core.AppContext;
import presentation.core.ConfigurableController;

import java.time.LocalDate;
import java.util.Date;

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
}
