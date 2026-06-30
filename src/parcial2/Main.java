package parcial2;

import java.util.Scanner;

public class Main {

    private static Scanner scanner = new Scanner(System.in);
    private static Biblioteca biblioteca = new Biblioteca();

    public static void main(String[] args) {

        biblioteca.cargarDatos();

        int opcion;

        do {
            mostrarMenu();
            opcion = EntradaUtil.leerEntero(scanner, "Ingrese una opcion: ");

            switch (opcion) {
                case 1:
                    registrarSocio();
                    break;

                case 2:
                    registrarLibro();
                    break;

                case 3:
                    biblioteca.listarSocios();
                    break;

                case 4:
                    biblioteca.listarLibrosDisponibles();
                    break;

                case 5:
                    buscarLibro();
                    break;

                case 6:
                    realizarPrestamo();
                    break;

                case 7:
                    registrarDevolucion();
                    break;

                case 8:
                    biblioteca.mostrarPrestamosActivos();
                    break;

                case 9:
                    generarInforme();
                    break;

                case 10:
                    guardarYFinalizar();
                    break;

                case 0:
                    System.out.println("Saliendo sin guardar...");
                    break;

                default:
                    System.out.println("Opcion invalida.");
                    break;
            }

        } while (opcion != 0 && opcion != 10);

        scanner.close();
    }

    private static void mostrarMenu() {
        System.out.println();
        System.out.println("===== BIBLIOTECA DIGITAL UTN AVELLANEDA =====");
        System.out.println("1. Registrar socio");
        System.out.println("2. Registrar libro");
        System.out.println("3. Listar socios registrados");
        System.out.println("4. Listar libros disponibles");
        System.out.println("5. Buscar libro por titulo");
        System.out.println("6. Registrar prestamo");
        System.out.println("7. Registrar devolucion");
        System.out.println("8. Mostrar prestamos activos");
        System.out.println("9. Generar informe institucional");
        System.out.println("10. Guardar informacion y finalizar");
        System.out.println("0. Salir sin guardar");
    }

    private static void registrarSocio() {
        System.out.println();
        System.out.println("=== REGISTRAR SOCIO ===");

        String dni = EntradaUtil.leerTextoNoVacio(scanner, "DNI: ");
        String nombre = EntradaUtil.leerTextoNoVacio(scanner, "Nombre: ");
        String apellido = EntradaUtil.leerTextoNoVacio(scanner, "Apellido: ");
        String email = EntradaUtil.leerTextoNoVacio(scanner, "Email: ");

        boolean registrado = biblioteca.registrarSocio(dni, nombre, apellido, email);

        if (registrado) {
            System.out.println("Socio registrado correctamente.");
        } else {
            System.out.println("No se pudo registrar. Ya existe un socio con ese DNI.");
        }
    }

    private static void registrarLibro() {
        System.out.println();
        System.out.println("=== REGISTRAR LIBRO ===");

        String codigo = EntradaUtil.leerTextoNoVacio(scanner, "Codigo: ");
        String titulo = EntradaUtil.leerTextoNoVacio(scanner, "Titulo: ");
        String autor = EntradaUtil.leerTextoNoVacio(scanner, "Autor: ");
        int anioPublicacion = EntradaUtil.leerEnteroMayorACero(scanner, "Anio de publicacion: ");

        boolean registrado = biblioteca.registrarLibro(codigo, titulo, autor, anioPublicacion);

        if (registrado) {
            System.out.println("Libro registrado correctamente.");
        } else {
            System.out.println("No se pudo registrar. Ya existe un libro con ese codigo.");
        }
    }

    private static void buscarLibro() {
        System.out.println();
        System.out.println("=== BUSCAR LIBRO POR TITULO ===");

        String titulo = EntradaUtil.leerTextoNoVacio(scanner, "Ingrese titulo o parte del titulo: ");

        biblioteca.buscarLibrosPorTitulo(titulo);
    }

    private static void realizarPrestamo() {
        System.out.println();
        System.out.println("=== REGISTRAR PRESTAMO ===");

        String codigoLibro = EntradaUtil.leerTextoNoVacio(scanner, "Codigo del libro: ");
        String dniSocio = EntradaUtil.leerTextoNoVacio(scanner, "DNI del socio: ");

        boolean realizado = biblioteca.realizarPrestamo(codigoLibro, dniSocio);

        if (realizado) {
            System.out.println("Prestamo registrado correctamente.");
        } else {
            System.out.println("No se pudo registrar el prestamo.");
        }
    }

    private static void registrarDevolucion() {
        System.out.println();
        System.out.println("=== REGISTRAR DEVOLUCION ===");

        int idPrestamo = EntradaUtil.leerEnteroMayorACero(scanner, "ID del prestamo: ");

        boolean devuelto = biblioteca.registrarDevolucion(idPrestamo);

        if (devuelto) {
            System.out.println("Devolucion registrada correctamente.");
        } else {
            System.out.println("No existe un prestamo activo con ese ID.");
        }
    }

    private static void generarInforme() {
        System.out.println();
        System.out.println("=== GENERAR INFORME INSTITUCIONAL ===");

        boolean generado = biblioteca.generarInforme("informe.txt");

        if (generado) {
            System.out.println("Informe generado correctamente.");
        } else {
            System.out.println("No se pudo generar el informe.");
        }
    }

    private static void guardarYFinalizar() {
        System.out.println();
        System.out.println("=== GUARDAR INFORMACION ===");

        boolean guardado = biblioteca.guardarDatos();

        if (guardado) {
            System.out.println("Informacion guardada correctamente.");
        } else {
            System.out.println("Ocurrio un error al guardar la informacion.");
        }

        System.out.println("Finalizando programa...");
    }
}