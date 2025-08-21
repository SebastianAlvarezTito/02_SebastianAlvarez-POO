package vallegrande.model;
import java.text.DecimalFormat;

/**
 * La clase CalculatorModel maneja la lógica de la calculadora.
 * Almacena los valores numéricos y el operador para los cálculos.
 */
public class CalculatorModel {
    private String a;
    private String b;
    private String operator;

    /**
     * Constructor para inicializar el modelo.
     */
    public CalculatorModel() {
        this.clearAll();
    }

    /**
     * Resetea todos los valores a su estado inicial.
     */
    public void clearAll() {
        this.a = "0";
        this.b = null;
        this.operator = null;
    }

    /**
     * Establece el primer número de la operación.
     * @param value El valor numérico como una cadena.
     */
    public void setA(String value) {
        this.a = value;
    }

    /**
     * Establece el segundo número de la operación.
     * @param value El valor numérico como una cadena.
     */
    public void setB(String value) {
        this.b = value;
    }

    /**
     * Establece el operador para la operación.
     * @param op El operador (+, -, ×, ÷).
     */
    public void setOperator(String op) {
        this.operator = op;
    }

    /**
     * Realiza el cálculo basado en el operador y los dos números.
     * @return El resultado de la operación como una cadena.
     */
    public String calculate() {
        if (a == null || b == null || operator == null) {
            return "Error";
        }
        
        double numA = Double.parseDouble(a);
        double numB = Double.parseDouble(b);
        double result = 0;

        switch (operator) {
            case "+":
                result = numA + numB;
                break;
            case "-":
                result = numA - numB;
                break;
            case "×":
                result = numA * numB;
                break;
            case "÷":
                // Manejar la división por cero
                if (numB == 0) {
                    return "Error";
                }
                result = numA / numB;
                break;
        }

        return removeZeroDecimal(result);
    }
    
    /**
     * Convierte el número a su valor absoluto.
     * @param value El valor numérico como cadena.
     * @return El valor absoluto como cadena.
     */
    public String toggleSign(String value) {
        double num = Double.parseDouble(value);
        num *= -1;
        return removeZeroDecimal(num);
    }

    /**
     * Convierte el número a un porcentaje.
     * @param value El valor numérico como cadena.
     * @return El valor en porcentaje como cadena.
     */
    public String getPercentage(String value) {
        double num = Double.parseDouble(value);
        num /= 100;
        return removeZeroDecimal(num);
    }
    
    /**
     * Convierte el número a su raíz cuadrada.
     * @param value El valor numérico como cadena.
     * @return La raíz cuadrada como cadena.
     */
    public String getSquareRoot(String value) {
        double num = Double.parseDouble(value);
        if (num < 0) {
            return "Error";
        }
        return removeZeroDecimal(Math.sqrt(num));
    }

    /**
     * Devuelve el valor del primer número.
     * @return El valor del primer número (cadena).
     */
    public String getA() {
        return a;
    }

    /**
     * Devuelve el valor del segundo número.
     * @return El valor del segundo número (cadena).
     */
    public String getB() {
        return b;
    }

    /**
     * Devuelve el operador.
     * @return El operador (cadena).
     */
    public String getOperator() {
        return operator;
    }

    /**
     * Elimina el decimal si el número es un entero (Ej: 5.0 -> 5).
     * @param num El número a formatear.
     * @return La cadena formateada.
     */
    private String removeZeroDecimal(double num) {
        if (num % 1 == 0) {
            return Integer.toString((int) num);
        }
        DecimalFormat df = new DecimalFormat("#.##########"); // Para evitar notación científica en números pequeños
        return df.format(num);
    }
}
