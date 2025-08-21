package ejercicios;

/**
 * Actividad 3: Crear una clase con atributos y métodos con valor de retorno.
 *
 * Objetivo: Explicar cómo un método puede calcular un valor y "devolverlo"
 * para que pueda ser utilizado en otro lugar del programa.
 */
class Circulo {
    // Atributos de la clase
    double radio;
    String color;

    /**
     * Método que calcula y devuelve el área del círculo.
     * @return El área del círculo como un valor de tipo double.
     */
    public double calcularArea() {
        return Math.PI * radio * radio;
    }

    /**
     * Método que devuelve la circunferencia del círculo.
     * @return La circunferencia del círculo como un valor de tipo double.
     */
    public double getCircunferencia() {
        return 2 * Math.PI * radio;
    }
}