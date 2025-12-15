import mvc.controller.CalculatorController;
import mvc.model.CalculatorModel;
import mvc.view.CalculatorView;

public class CalculatorApp {

    public static void main(String[] args) {

        // Beweis: die View ist unabhängig von dem Model und Controller:
            // CalculatorView view = new CalculatorView();

        // Auch das Model ist unabhängig von seiner View:
            // CalculatorModel model = new CalculatorModel();
            // model.addTwoNumbers(15,7);
            // int result = model.getCalculation_result();
            // System.out.println(result);

        new CalculatorController(new CalculatorView(), new CalculatorModel());

    }
}
