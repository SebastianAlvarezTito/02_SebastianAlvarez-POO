package ejercicios;

/**
 * Actividad 5: Crear una clase con atributos y método constructor.
 *
 * Objetivo: Enseñar cómo se usa un constructor para inicializar los atributos
 * de un objeto en el momento de su creación.
 */
class Estudiante {
    // Atributos de la clase
    String nombre;
    int numeroIdentificacion;

    /**
     * Método constructor de la clase Estudiante.
     * Se llama automáticamente al crear un nuevo objeto Estudiante.
     * @param nombreEstudiante El nombre del estudiante.
     * @param idEstudiante El número de identificación del estudiante.
     */
    public Estudiante(String nombreEstudiante, int idEstudiante) {
        this.nombre = nombreEstudiante;
        this.numeroIdentificacion = idEstudiante;
        System.out.println("Se ha creado un nuevo objeto Estudiante.");
    }

    /**
     * Método para mostrar la información del estudiante.
     */
    public void mostrarInfo() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Número de Identificación: " + numeroIdentificacion);
    }
}