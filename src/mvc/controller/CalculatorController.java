package mvc.controller;

import mvc.model.CalculatorModel;
import mvc.view.CalculatorView;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CalculatorController {

    private CalculatorView calculatorView;
    private CalculatorModel calculatorModel;

    public CalculatorController(CalculatorView calculatorView, CalculatorModel calculatorModel) {
        this.calculatorView = calculatorView;
        this.calculatorModel = calculatorModel;

        // TODO: Listener für den Button in der View fehlt noch
        calculatorView.set_btn_calculate(new CalculateButtonListener());
    }

    private class CalculateButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            int firstNumber = calculatorView.get_Txt_first_number();
            int secondNumber = calculatorView.get_Txt_second_number();

            calculatorModel.addTwoNumbers(firstNumber, secondNumber);
            int result = calculatorModel.getCalculation_result();

            calculatorView.set_txt_result(result);
        }
    }
}
