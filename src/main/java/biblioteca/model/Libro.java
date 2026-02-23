package biblioteca.model;

// clase que representa la entidad Libro dentro del sistema
public class Libro {

    // identificador único del libro
    private int id;
    // título del libro
    private String titulo;
    // autor del libro
    private String autor;
    // estado del libro: true = disponible false = prestado
    private boolean disponible;

    // constructor: recibe los datos del libro y lo marca disponible por defecto
    public Libro(int id, String titulo, String autor) {
        this.id = id;           // Asignamos el ID
        this.titulo = titulo;   // Asignamos el título
        this.autor = autor;     // Asignamos el autor
        this.disponible = true; // Todo libro nuevo inicia como disponible
    }

    // retorna el ID del libro
    public int getId() { return id; }

    // retorna el título del libro
    public String getTitulo() { return titulo; }

    // retorna el autor del libro
    public String getAutor() { return autor; }

    // retorna true si el libro está disponible, false si está prestado
    public boolean isDisponible() { return disponible; }

    // cambia el estado del libro (disponible o prestado)
    public void setDisponible(boolean disponible) {
        this.disponible = disponible; // Actualizamos el estado
    }

    // devuelve una representación en texto del libro para mostrar en consola
    @Override
    public String toString() {
        return "ID: " + id
                + " | Titulo: " + titulo
                + " | Autor: " + autor
                // Si está disponible muestra "Disponible", si no "Prestado"
                + " | Estado: " + (disponible ? "Disponible" : "Prestado");
    }
}