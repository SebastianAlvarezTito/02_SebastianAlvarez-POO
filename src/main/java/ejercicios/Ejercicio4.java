package ejercicios;

/**
 * Actividad 4: Crear una clase con atributos y métodos con parámetros.
 *
 * Objetivo: Demostrar cómo se le puede pasar información a un método para
 * que realice una acción específica con esos datos.
 */
class Tienda {
    // Atributos de la clase
    String nombre;
    int inventario;

    /**
     * Método para agregar productos al inventario.
     * @param cantidad La cantidad de productos a agregar.
     * @param producto El nombre del producto a agregar.
     */
    public void agregarProducto(String producto, int cantidad) {
        inventario += cantidad;
        System.out.println("Se han agregado " + cantidad + " unidades de " + producto + " a la tienda " + nombre + ".");
        System.out.println("Inventario total: " + inventario);
    }

    /**
     * Método para vender productos del inventario.
     * @param cantidad La cantidad de productos a vender.
     * @param producto El nombre del producto a vender.
     */
    public void venderProducto(String producto, int cantidad) {
        if (inventario >= cantidad) {
            inventario -= cantidad;
            System.out.println("Se han vendido " + cantidad + " unidades de " + producto + " de la tienda " + nombre + ".");
            System.out.println("Inventario restante: " + inventario);
        } else {
            System.out.println("No hay suficiente inventario para vender " + cantidad + " unidades de " + producto + ".");
        }
    }
}