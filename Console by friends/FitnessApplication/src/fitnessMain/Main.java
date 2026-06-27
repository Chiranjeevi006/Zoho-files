package fitnessMain;
import view.FitnessView;
import controller.FitnessController;


public class Main {
    public static void main(String[] args) {

        FitnessView view = new FitnessView();
        FitnessController controller = new FitnessController(view);
        controller.startApp();
    }
}
