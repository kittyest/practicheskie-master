package prac22;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CalculatorController implements ActionListener {
    private final RpnModel model;
    private final CalculatorView view;

    public CalculatorController(RpnModel model, CalculatorView view) {
        this.model = model;
        this.view = view;
        this.view.addButtonListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand();
        String current = view.getExpression();

        switch (cmd) {
            case "C":
                view.setDisplay("");
                break;
            case "Space":
                view.setDisplay(current + " ");
                break;
            case "=":
                try {
                    double result = model.evaluate(current);
                    view.setDisplay(String.valueOf(result));
                } catch (Exception ex) {
                    view.showError(ex.getMessage());
                }
                break;
            default:
                if ("+-*/".contains(cmd)) {
                    view.setDisplay(current + (current.endsWith(" ") || current.isEmpty() ? "" : " ") + cmd + " ");
                } else {
                    view.setDisplay(current + cmd);
                }
                break;
        }
    }
}

