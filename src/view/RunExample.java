package view;

import controller.Controller;
import model.myException.MyException;

public class RunExample extends Command {
    private final Controller ctrl;

    public RunExample(String key, String desc, Controller ctrl) {
        super(key, desc);
        this.ctrl = ctrl;
    }

    @Override
    public void execute() {

        if (ctrl == null) {
            System.out.println("Program was not executed due to typecheck errors.");
            return;
        }

        try {
            model.state.Out out = null;
            if (ctrl instanceof controller.ProgramController programController) {
                if (!programController.getRepository().getPrgList().isEmpty()) {
                    out = programController.getRepository().getPrgList().get(0).out();
                }
            }

            ctrl.allSteps();

            if (out != null) {
                System.out.println("Result: " + out);
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
