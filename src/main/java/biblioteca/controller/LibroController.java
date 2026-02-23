package biblioteca.controller;

import biblioteca.model.Libro;
import biblioteca.service.LibroService;
import biblioteca.view.LibroView;
import java.util.List;

// controlador: intermediario entre la Vista y el Servicio
// valida las entradas del usuario y delega la lógica al servicio
public class LibroController {

    // dependencia al servicio que contiene la lógica de negocio
    private LibroService service;

    // dependencia a la vista que muestra mensajes al usuario
    private LibroView view;

    // constructor con dependencias
    public LibroController(LibroService service, LibroView view) {
        this.service = service; // Recibimos el servicio
        this.view = view;       // Recibimos la vista
    }

    // RF-01: valida los datos y registra un nuevo libro
    public void registrarLibro(String titulo, String autor) {
        // validamos que el título no esté vacío (RNF-01)
        if (titulo == null || titulo.trim().isEmpty()) {
            view.mostrarError("El titulo no puede estar vacio.");
            return; // detenemos la ejecución
        }
        // validamos que el autor no esté vacío (RNF-01)
        if (autor == null || autor.trim().isEmpty()) {
            view.mostrarError("El autor no puede estar vacio.");
            return; // detenemos la ejecución
        }
        // delegamos el registro al servicio con los datos limpios
        service.registrarLibro(titulo.trim(), autor.trim());
        // confirmamos la operación al usuario
        view.mostrarMensaje("Libro registrado exitosamente.");
    }

    // RF-02: obtiene la lista y la envía a la vista para mostrarla
    public void listarLibros() {
        // pedimos la lista al servicio
        List<Libro> lista = service.listarLibros();
        // se la pasamos a la vista para que la muestre
        view.mostrarLibros(lista);
    }

    // RF-03: solicita el préstamo al servicio y comunica el resultado
    public void prestarLibro(int id) {
        // intentamos prestar el libro en el servicio
        boolean ok = service.prestarLibro(id);
        // si fue exitoso mostramos confirmación, si no mostramos error
        if (ok) view.mostrarMensaje("Libro prestado correctamente.");
        else    view.mostrarError("No se pudo prestar. Verifique el ID y que el libro este disponible.");
    }

    // RF-04: solicita la devolución al servicio y comunica el resultado
    public void devolverLibro(int id) {
        // intentamos devolver el libro en el servicio
        boolean ok = service.devolverLibro(id);
        // si fue exitoso mostramos confirmación, si no mostramos error
        if (ok) view.mostrarMensaje("Libro devuelto correctamente.");
        else    view.mostrarError("No se pudo devolver. Verifique el ID y que el libro este prestado.");
    }
}