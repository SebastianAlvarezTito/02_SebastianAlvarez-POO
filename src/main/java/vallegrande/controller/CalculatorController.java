package vallegrande.controller;

import vallegrande.model.CalculatorModel;
import vallegrande.view.CalculatorView;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Arrays;

/**
 * La clase CalculatorController actúa como el intermediario entre la Vista y el Modelo.
 * Maneja los eventos de la GUI y actualiza la vista con los resultados del modelo.
 */
public class CalculatorController implements ActionListener {

    private final CalculatorModel model;
    private final CalculatorView view;

    private final String[] operators = {"+", "-", "×", "÷"};
    private final String[] topSymbols = {"AC", "+/-", "%", "√"};

    /**
     * Constructor que enlaza el Modelo y la Vista.
     * @param model La instancia de CalculatorModel.
     * @param view La instancia de CalculatorView.
     */
    public CalculatorController(CalculatorModel model, CalculatorView view) {
        this.model = model;
        this.view = view;
        this.view.addActionListener(this);
    }

    /**
     * Implementación del método actionPerformed de la interfaz ActionListener.
     * Se activa cuando un botón de la GUI es presionado.
     * @param e El evento de acción generado por el botón.
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        JButton button = (JButton) e.getSource();
        String buttonValue = button.getText().trim();
        String currentDisplay = view.getDisplayText();

        if (Arrays.asList(operators).contains(buttonValue)) {
            // Manejar operadores (+, -, ×, ÷)
            if (model.getOperator() == null) {
                model.setA(currentDisplay);
                view.setDisplayText("0");
            }
            model.setOperator(buttonValue);
        } else if (buttonValue.equals("=")) {
            // Manejar el botón de igual
            if (model.getOperator() != null) {
                model.setB(currentDisplay);
                String result = model.calculate();
                view.setDisplayText(result);
                model.clearAll();
                model.setA(result); // Permite continuar la operación con el resultado
            }
        } else if (buttonValue.equals("AC")) {
            // Limpiar la pantalla y el modelo
            model.clearAll();
            view.setDisplayText("0");
        } else if (buttonValue.equals("+/-")) {
            // Cambiar el signo del número en pantalla
            String result = model.toggleSign(currentDisplay);
            view.setDisplayText(result);
        } else if (buttonValue.equals("%")) {
            // Calcular el porcentaje
            String result = model.getPercentage(currentDisplay);
            view.setDisplayText(result);
        } else if (buttonValue.equals("√")) {
            // Calcular la raíz cuadrada
            String result = model.getSquareRoot(currentDisplay);
            view.setDisplayText(result);
        } else {
            // Manejar dígitos y el punto decimal
            if (buttonValue.equals(".")) {
                if (!currentDisplay.contains(".")) {
                    view.setDisplayText(currentDisplay + buttonValue);
                }
            } else { // Es un dígito
                if (currentDisplay.equals("0")) {
                    view.setDisplayText(buttonValue);
                } else {
                    view.setDisplayText(currentDisplay + buttonValue);
                }
            }
        }
    }
}
