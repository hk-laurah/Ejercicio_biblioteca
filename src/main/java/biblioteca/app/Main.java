package biblioteca.app;

import biblioteca.controller.LibroController;
import biblioteca.service.LibroService;
import biblioteca.service.LibroServiceImpl;
import biblioteca.view.LibroView;
import java.util.Scanner;

// clase principal: punto de entrada de la aplicación
// crea las dependencias e inicia el menú interactivo
public class Main {

    public static void main(String[] args) {
        // creamos la capa de servicio con la lógica de negocio
        LibroService service = new LibroServiceImpl();
        // creamos la capa de vista para mostrar mensajes
        LibroView view = new LibroView();
        // creamos el controlador inyectando el servicio y la vista
        LibroController ctrl = new LibroController(service, view);

        // scanner para leer las entradas del usuario por consola
        Scanner scanner = new Scanner(System.in);
        // variable que controla si el menú sigue activo
        boolean ejecutando = true;

        // ciclo principal: se repite hasta que el usuario elija salir
        while (ejecutando) {
            // mostramos el menú de opciones
            mostrarMenu();
            // leemos la opción ingresada por el usuario
            String opcion = scanner.nextLine().trim();

            // procesamos la opción seleccionada
            switch (opcion) {
                case "1":
                    // RF-01: pedimos datos y registramos el libro
                    System.out.print("Titulo del libro: ");
                    String titulo = scanner.nextLine();
                    System.out.print("Autor del libro: ");
                    String autor = scanner.nextLine();
                    ctrl.registrarLibro(titulo, autor);
                    break;

                case "2":
                    // RF-02: listamos todos los libros
                    ctrl.listarLibros();
                    break;

                case "3":
                    // RF-03: pedimos el ID y prestamos el libro
                    System.out.print("ID del libro a prestar: ");
                    ctrl.prestarLibro(leerInt(scanner));
                    break;

                case "4":
                    // RF-04: pedimos el ID y devolvemos el libro
                    System.out.print("ID del libro a devolver: ");
                    ctrl.devolverLibro(leerInt(scanner));
                    break;

                case "5":
                    // el usuario elige salir: terminamos el ciclo
                    ejecutando = false;
                    System.out.println("Hasta luego!");
                    break;

                default:
                    // opción no reconocida
                    System.out.println("[AVISO] Opcion no valida.");
            }
        }
        // cerramos el scanner para liberar recursos
        scanner.close();
    }

    // muestra las opciones del menú principal en consola
    private static void mostrarMenu() {
        System.out.println("\n SISTEMA DE PRESTAMO DE LIBROS ");
        System.out.println("1. Registrar libro");
        System.out.println("2. Lista de libros");
        System.out.println("3. Prestar libro");
        System.out.println("4. Devolver libro");
        System.out.println("5. Salir");
        System.out.print("Seleccione una opcion: ");
    }

    // lee un número entero desde consola
    // si el usuario escribe algo que no es número, retorna -1
    private static int leerInt(Scanner scanner) {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            // el formato ingresado no es un número válido
            return -1;
        }
    }
}