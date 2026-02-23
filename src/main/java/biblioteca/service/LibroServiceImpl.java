package biblioteca.service;

import biblioteca.model.Libro;
import java.util.ArrayList;
import java.util.List;

// implementación de LibroService con toda la lógica de negocio
public class LibroServiceImpl implements LibroService {

    // lista interna donde se almacenan todos los libros en memoria
    private List<Libro> libros;

    // contador que genera IDs únicos y secuenciales para cada libro
    private int contadorId;

    // constructor: inicializa la lista vacía y el contador en 1
    public LibroServiceImpl() {
        this.libros = new ArrayList<>(); // Lista vacía al iniciar
        this.contadorId = 1;             // El primer libro tendrá ID = 1
    }

    // RF-01: crea un nuevo libro y lo agrega a la lista
    @Override
    public void registrarLibro(String titulo, String autor) {
        // creamos el objeto Libro con el ID actual
        Libro nuevo = new Libro(contadorId, titulo, autor);
        // lo agregamos a la lista del sistema
        libros.add(nuevo);
        // incrementamos el contador para el próximo libro
        contadorId++;
    }

    // RF-02: retorna la lista completa de libros
    @Override
    public List<Libro> listarLibros() {
        return libros; // devolvemos la lista tal como está
    }

    // RF-03: presta un libro si existe y está disponible
    @Override
    public boolean prestarLibro(int id) {
        // buscamos el libro por su ID
        Libro libro = buscarPorId(id);
        // si no existe, retornamos false
        if (libro == null) return false;
        // si ya está prestado, no se puede prestar de nuevo (RNF-02)
        if (!libro.isDisponible()) return false;
        // cambiamos el estado a prestado
        libro.setDisponible(false);
        // operación exitosa
        return true;
    }

    // RF-04: Devuelve un libro si existe y está prestado
    @Override
    public boolean devolverLibro(int id) {
        // Buscamos el libro por su ID
        Libro libro = buscarPorId(id);
        // Si no existe, retornamos false
        if (libro == null) return false;
        // Si ya está disponible, no hay nada que devolver
        if (libro.isDisponible()) return false;
        // Restauramos el estado a disponible
        libro.setDisponible(true);
        // Operación exitosa
        return true;
    }

    // Método auxiliar privado: busca un libro por ID en la lista
    private Libro buscarPorId(int id) {
        // Recorremos toda la lista
        for (Libro l : libros) {
            // Si el ID coincide, retornamos ese libro
            if (l.getId() == id) return l;
        }
        // Si no se encontró retornamos null
        return null;
    }
}