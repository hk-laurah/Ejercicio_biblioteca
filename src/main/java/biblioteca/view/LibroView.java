package biblioteca.view;

import biblioteca.model.Libro;
import java.util.List;

// capa de presentación: centraliza todos los mensajes que ve el usuario
public class LibroView {

    // muestra un mensaje de operación exitosa con prefijo [OK]
    public void mostrarMensaje(String mensaje) {
        System.out.println("[OK] " + mensaje);
    }

    // muestra un mensaje de error con prefijo [ERROR]
    public void mostrarError(String error) {
        System.out.println("[ERROR] " + error);
    }

    // muestra la lista completa de libros o un aviso si está vacía
    public void mostrarLibros(List<Libro> libros) {
        // Verificamos si hay libros registrados
        if (libros.isEmpty()) {
            System.out.println("[AVISO] No hay libros registrados.");
            return; // salimos sin mostrar nada más
        }
        // encabezado de la lista
        System.out.println("\nLISTA DE LIBROS");
        // recorremos e imprimimos cada libro usando su toString()
        for (Libro libro : libros) {
            System.out.println(libro.toString());
        }
    }
}