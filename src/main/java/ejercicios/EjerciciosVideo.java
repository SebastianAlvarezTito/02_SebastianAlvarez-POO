package ejercicios;

// Importar las clases de los otros archivos
import ejercicios.Coche;
import ejercicios.Circulo;
import ejercicios.Tienda;
import ejercicios.Estudiante;

/**
 * Clase principal para probar los ejercicios.
 * Puedes usar esta clase para instanciar objetos y llamar a sus métodos en tu video.
 */
public class EjerciciosVideo {
    public static void main(String[] args) {
        // Ejemplo para la Actividad 2: Coche
        System.out.println("--- Probando la Actividad 2 (Coche) ---");
        Coche miCoche = new Coche();
        miCoche.marca = "Toyota";
        miCoche.velocidad = 0;
        miCoche.acelerar();
        miCoche.acelerar();
        miCoche.frenar();

        System.out.println("\n--- Probando la Actividad 3 (Círculo) ---");
        // Ejemplo para la Actividad 3: Círculo
        Circulo miCirculo = new Circulo();
        miCirculo.radio = 5.0;
        miCirculo.color = "Rojo";
        double area = miCirculo.calcularArea();
        double circunferencia = miCirculo.getCircunferencia();
        System.out.println("El área del círculo es: " + area);
        System.out.println("La circunferencia del círculo es: " + circunferencia);

        System.out.println("\n--- Probando la Actividad 4 (Tienda) ---");
        // Ejemplo para la Actividad 4: Tienda
        Tienda miTienda = new Tienda();
        miTienda.nombre = "La Esquina";
        miTienda.inventario = 100;
        miTienda.agregarProducto("Leche", 50);
        miTienda.venderProducto("Leche", 30);
        miTienda.venderProducto("Leche", 150); // Intento de vender más de lo que hay

        System.out.println("\n--- Probando la Actividad 5 (Estudiante) ---");
        // Ejemplo para la Actividad 5: Estudiante
        Estudiante nuevoEstudiante = new Estudiante("Ana García", 12345);
        nuevoEstudiante.mostrarInfo();
    }
}