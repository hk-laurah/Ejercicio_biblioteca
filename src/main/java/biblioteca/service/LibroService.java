package biblioteca.service;

import biblioteca.model.Libro;
import java.util.List;

// interfaz que define el contrato de operaciones del sistema (RF-01 a RF-04)
public interface LibroService {

    // RF-01: registra un nuevo libro con título y autor
    void registrarLibro(String titulo, String autor);

    // RF-02: retorna la lista completa de libros registrados
    List<Libro> listarLibros();

    // RF-03: intenta prestar un libro por ID, retorna true si fue exitoso
    boolean prestarLibro(int id);

    // RF-04: intenta devolver un libro por ID, retorna true si fue exitoso
    boolean devolverLibro(int id);
}