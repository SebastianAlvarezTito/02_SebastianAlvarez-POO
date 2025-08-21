package vallegrande;

import vallegrande.controller.CalculatorController;
import vallegrande.model.CalculatorModel;
import vallegrande.view.CalculatorView;

/**
 * La clase App es el punto de entrada de la aplicación de la calculadora.
 * Inicializa las clases Model, View y Controller y las conecta.
 */
public class App {
    public static void main(String[] args) throws Exception {
        // Inicializar el modelo, la vista y el controlador
        CalculatorModel model = new CalculatorModel();
        CalculatorView view = new CalculatorView();
        CalculatorController controller = new CalculatorController(model, view);
        
        // Mostrar la ventana de la calculadora
        view.show();
    }
}
