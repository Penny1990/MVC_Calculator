package mvc.view;

import mvc.controller.CalculatorController;

import javax.swing.*;
import java.awt.event.ActionListener;

public class CalculatorView extends JFrame {

    // JFrame = TopLevelContainer

    // JPanel = Leinwand
    JPanel pnl_calculation = new JPanel();

    // JTextfield
    private JTextField _txt_first_number = new JTextField(5);
    private JTextField _txt_second_number = new JTextField(5);
    private JTextField _txt_result = new JTextField(5);

    // JLabel
    private JLabel _lbl_addition = new JLabel("+");

    // JButton
    private JButton _btn_calculate = new JButton("=");


    // Konstruktor View
    public CalculatorView() {

        // Wird der Leinwand (JPanel) hinzugefügt
        // Der default LayoutManager richtet alles von links nach rechts aus
        pnl_calculation.add(_txt_first_number);
        pnl_calculation.add(_lbl_addition);
        pnl_calculation.add(_txt_second_number);
        pnl_calculation.add(_btn_calculate);
        pnl_calculation.add(_txt_result);

        // Füge das JPanel dem JFrame hinzu
        add(pnl_calculation);

        setSize(600,200);  // Größe des Fensters setzen
        setTitle("Mini-Calculator");  // Titel setzen
        setVisible(true);  // Lässt Fenster anzeigen
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  // Beendet das Programm mit 'x'
    }

    // Getter / Setter
    public int get_Txt_first_number() {
        String first_number = _txt_first_number.getText();
        return Integer.parseInt(first_number);
    }

    public int get_Txt_second_number() {
        String second_number = _txt_second_number.getText();
        return Integer.parseInt(second_number);
    }

    public void set_txt_result(int result) {
        this._txt_result.setText(Integer.toString(result));
    }

    public void set_btn_calculate(ActionListener listener) {
        this._btn_calculate.addActionListener(listener);
    }

}
