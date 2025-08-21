package ejercicios;

/**
 * Actividad 2: Crear una clase con atributos y métodos.
 *
 * Objetivo: Demostrar cómo se define una clase con variables (atributos) y
 * funciones (métodos). Los métodos simplemente realizan una acción sin devolver
 * un valor.
 */
class Coche {
    // Atributos de la clase
    String marca;
    int velocidad;

    /**
     * Método para acelerar el coche.
     * No devuelve un valor y toma parámetros.
     */
    public void acelerar() {
        velocidad += 10;
        System.out.println("El coche de marca " + marca + " ha acelerado. Velocidad actual: " + velocidad + " km/h.");
    }

    /**
     * Método para frenar el coche.
     * No devuelve un valor ni toma parámetros.
     */
    public void frenar() {
        if (velocidad > 0) {
            velocidad -= 10;
        }
        System.out.println("El coche de marca " + marca + " ha frenado. Velocidad actual: " + velocidad + " km/h.");
    }
}