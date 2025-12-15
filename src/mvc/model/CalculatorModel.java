package mvc.model;

public class CalculatorModel {

    private int calculation_result;

    public void addTwoNumbers(int firstNumber, int secondNumber) {
        calculation_result += firstNumber + secondNumber;
    }

    public int getCalculation_result() {
        return calculation_result;
    }
}
