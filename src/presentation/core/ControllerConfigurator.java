package presentation.core;

public class ControllerConfigurator
{
    private final AppContext ctx;

    public ControllerConfigurator(AppContext ctx) {
        this.ctx = ctx;
    }

    public void configure(Object controller) {
        if (controller instanceof ConfigurableController c) {
            c.configure(ctx);
        }
    }
}
