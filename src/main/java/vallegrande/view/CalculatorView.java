package vallegrande.view;
import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.Arrays;

/**
 * La clase CalculatorView representa la interfaz de usuario de la calculadora.
 * Se encarga de la creación de la GUI y la visualización.
 */
public class CalculatorView {
    private final int boardWidth = 360;
    private final int boardHeight = 540;

    private final Color customLightGray = new Color(212, 212, 210);
    private final Color customDarkGray = new Color(80, 80, 80);
    private final Color customBlack = new Color(28, 28, 28);
    private final Color customOrange = new Color(255, 149, 0);

    private final String[] buttonValues = {
            "AC", "+/-", "%", "÷",
            "7", "8", "9", "×",
            "4", "5", "6", "-",
            "1", "2", "3", "+",
            "0", ".", "√", "="
    };
    private final String[] rightSymbols = { "÷", "×", "-", "+", "=" };
    private final String[] topSymbols = { "AC", "+/-", "%", "√" };

    private JFrame frame;
    private JLabel displayLabel;
    private JPanel buttonsPanel;
    private JButton[] buttons;

    /**
     * Constructor que inicializa y configura la interfaz gráfica de la calculadora.
     */
    public CalculatorView() {
        // Configurar la ventana principal (JFrame)
        frame = new JFrame("Calculadora");
        frame.setSize(boardWidth, boardHeight);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        // Configurar la etiqueta de la pantalla
        displayLabel = new JLabel("0", JLabel.RIGHT);
        displayLabel.setBackground(customBlack);
        displayLabel.setForeground(Color.white);
        displayLabel.setFont(new Font("Arial", Font.PLAIN, 80));
        displayLabel.setOpaque(true);
        displayLabel.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10)); // Padding

        // Añadir la pantalla a la ventana
        JPanel displayPanel = new JPanel(new BorderLayout());
        displayPanel.add(displayLabel);
        frame.add(displayPanel, BorderLayout.NORTH);

        // Configurar el panel de botones
        buttonsPanel = new JPanel(new GridLayout(5, 4, 1, 1)); // 1px de espacio entre botones
        buttonsPanel.setBackground(customBlack);

        // Crear los botones
        buttons = new JButton[buttonValues.length];
        for (int i = 0; i < buttonValues.length; i++) {
            String buttonValue = buttonValues[i];
            JButton button = new JButton(buttonValue);
            button.setFont(new Font("Arial", Font.PLAIN, 30));
            button.setFocusable(false);
            button.setBorder(new LineBorder(customBlack));

            if (Arrays.asList(topSymbols).contains(buttonValue)) {
                button.setBackground(customLightGray);
                button.setForeground(customBlack);
            } else if (Arrays.asList(rightSymbols).contains(buttonValue)) {
                button.setBackground(customOrange);
                button.setForeground(Color.white);
            } else {
                button.setBackground(customDarkGray);
                button.setForeground(Color.white);
            }

            buttons[i] = button;
            buttonsPanel.add(button);
        }

        // Estilo especial para el botón "0"
        buttons[16].setLayout(new GridLayout(1, 2));
        buttons[16].setText("");
        JLabel zeroLabel = new JLabel("0");
        zeroLabel.setForeground(Color.WHITE);
        zeroLabel.setFont(new Font("Arial", Font.PLAIN, 30));
        zeroLabel.setBorder(BorderFactory.createEmptyBorder(0, 30, 0, 0));
        zeroLabel.setHorizontalAlignment(JLabel.LEFT);
        buttons[16].add(zeroLabel);

        frame.add(buttonsPanel);
    }

    /**
     * Muestra la ventana de la calculadora.
     */
    public void show() {
        frame.setVisible(true);
    }

    /**
     * Agrega un listener de acción a cada botón.
     * 
     * @param listener El ActionListener que manejará los eventos de los botones.
     */
    public void addActionListener(ActionListener listener) {
        for (JButton button : buttons) {
            button.addActionListener(listener);
        }
    }

    /**
     * Obtiene el valor del texto en la pantalla.
     * 
     * @return El texto de la pantalla.
     */
    public String getDisplayText() {
        return displayLabel.getText();
    }

    /**
     * Establece el texto en la pantalla.
     * 
     * @param text El texto a mostrar.
     */
    public void setDisplayText(String text) {
        displayLabel.setText(text);
    }
}