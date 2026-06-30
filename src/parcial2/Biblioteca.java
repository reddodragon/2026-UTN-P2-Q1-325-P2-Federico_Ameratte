package parcial2;

import java.time.LocalDateTime;
import java.util.ArrayList;

public class Biblioteca implements Informable {

    private Repositorio<Libro> repositorioLibros;
    private Repositorio<Socio> repositorioSocios;
    private Repositorio<Prestamo> repositorioPrestamos;

    private int proximoIdPrestamo;

    private static final String ARCHIVO_LIBROS = "libros.dat";
    private static final String ARCHIVO_SOCIOS = "socios.dat";
    private static final String ARCHIVO_PRESTAMOS = "prestamos.dat";

    public Biblioteca() {
        this.repositorioLibros = new Repositorio<>();
        this.repositorioSocios = new Repositorio<>();
        this.repositorioPrestamos = new Repositorio<>();
        this.proximoIdPrestamo = 1;
    }

    public boolean registrarSocio(String dni, String nombre, String apellido, String email) {
        if (buscarSocioPorDni(dni) != null) {
            return false;
        }

        Socio socio = new Socio(dni, nombre, apellido, email);
        return repositorioSocios.agregar(socio);
    }

    public boolean registrarLibro(String codigo, String titulo, String autor, int anioPublicacion) {
        if (buscarLibroPorCodigo(codigo) != null) {
            return false;
        }

        Libro libro = new Libro(codigo, titulo, autor, anioPublicacion, 0);
        return repositorioLibros.agregar(libro);
    }

    public void listarSocios() {
        if (repositorioSocios.listar().isEmpty()) {
            System.out.println("No hay socios registrados.");
            return;
        }

        for (Socio socio : repositorioSocios.listar()) {
            System.out.println(socio);
        }
    }

    public void listarLibrosDisponibles() {
        boolean hayLibrosDisponibles = false;

        for (Libro libro : repositorioLibros.listar()) {
            if (libro.getDisponible()) {
                System.out.println(libro);
                hayLibrosDisponibles = true;
            }
        }

        if (!hayLibrosDisponibles) {
            System.out.println("No hay libros disponibles.");
        }
    }

    public void listarTodosLosLibros() {
        if (repositorioLibros.listar().isEmpty()) {
            System.out.println("No hay libros registrados.");
            return;
        }

        for (Libro libro : repositorioLibros.listar()) {
            System.out.println(libro);
        }
    }

    public Libro buscarLibroPorCodigo(String codigo) {
        for (Libro libro : repositorioLibros.listar()) {
            if (libro.getCodigo().equalsIgnoreCase(codigo)) {
                return libro;
            }
        }

        return null;
    }

    public void buscarLibrosPorTitulo(String titulo) {
        boolean encontrado = false;

        for (Libro libro : repositorioLibros.listar()) {
            if (libro.getTitulo().toLowerCase().contains(titulo.toLowerCase())) {
                System.out.println(libro);
                encontrado = true;
            }
        }

        if (!encontrado) {
            System.out.println("No se encontraron libros con ese título.");
        }
    }

    public Socio buscarSocioPorDni(String dni) {
        for (Socio socio : repositorioSocios.listar()) {
            if (socio.getDni().equals(dni)) {
                return socio;
            }
        }

        return null;
    }

    public boolean realizarPrestamo(String codigoLibro, String dniSocio) {
        Libro libro = buscarLibroPorCodigo(codigoLibro);

        if (libro == null) {
            System.out.println("No existe un libro con ese código.");
            return false;
        }

        if (!libro.getDisponible()) {
            System.out.println("El libro no está disponible.");
            return false;
        }

        Socio socio = buscarSocioPorDni(dniSocio);

        if (socio == null) {
            System.out.println("No existe un socio con ese DNI.");
            return false;
        }

        Prestamo prestamo = new Prestamo(proximoIdPrestamo, libro, socio, true);
        proximoIdPrestamo++;

        libro.setDisponible(false);
        libro.incremetarCantidadPrestamos();

        repositorioPrestamos.agregar(prestamo);

        return true;
    }

    public boolean registrarDevolucion(int idPrestamo) {
        Prestamo prestamo = buscarPrestamoActivoPorId(idPrestamo);

        if (prestamo == null) {
            return false;
        }

        prestamo.registrarDevoliciones();

        Libro libroRegistrado = buscarLibroPorCodigo(prestamo.getLibro().getCodigo());

        if (libroRegistrado != null) {
            libroRegistrado.setDisponible(true);
        }

        return true;
    }

    public Prestamo buscarPrestamoActivoPorId(int idPrestamo) {
        for (Prestamo prestamo : repositorioPrestamos.listar()) {
            if (prestamo.getIdPrestamo() == idPrestamo && prestamo.isActivo()) {
                return prestamo;
            }
        }

        return null;
    }

    public void mostrarPrestamosActivos() {
        boolean hayPrestamosActivos = false;

        for (Prestamo prestamo : repositorioPrestamos.listar()) {
            if (prestamo.isActivo()) {
                System.out.println(prestamo);
                hayPrestamosActivos = true;
            }
        }

        if (!hayPrestamosActivos) {
            System.out.println("No hay préstamos activos.");
        }
    }

    public int contarPrestamosActivos() {
        int cantidad = 0;

        for (Prestamo prestamo : repositorioPrestamos.listar()) {
            if (prestamo.isActivo()) {
                cantidad++;
            }
        }

        return cantidad;
    }

    public int contarLibrosDisponibles() {
        int cantidad = 0;

        for (Libro libro : repositorioLibros.listar()) {
            if (libro.getDisponible()) {
                cantidad++;
            }
        }

        return cantidad;
    }

    public Libro obtenerLibroMasSolicitado() {
        Libro libroMasSolicitado = null;

        for (Libro libro : repositorioLibros.listar()) {
            if (libroMasSolicitado == null
                    || libro.getCantiddadPrestamos() > libroMasSolicitado.getCantiddadPrestamos()) {
                libroMasSolicitado = libro;
            }
        }

        return libroMasSolicitado;
    }

    @Override
    public boolean generarInforme(String rutaArchivo) {
        StringBuilder informe = new StringBuilder();

        informe.append("===== INFORME INSTITUCIONAL BIBLIOTECA UTN AVELLANEDA =====\n");
        informe.append("Fecha y hora de generación: ").append(LocalDateTime.now()).append("\n");
        informe.append("Cantidad total de socios registrados: ").append(repositorioSocios.cantidad()).append("\n");
        informe.append("Cantidad total de libros registrados: ").append(repositorioLibros.cantidad()).append("\n");
        informe.append("Cantidad de préstamos activos: ").append(contarPrestamosActivos()).append("\n");
        informe.append("Cantidad de libros disponibles: ").append(contarLibrosDisponibles()).append("\n");

        Libro libroMasSolicitado = obtenerLibroMasSolicitado();

        if (libroMasSolicitado != null && libroMasSolicitado.getCantiddadPrestamos() > 0) {
            informe.append("Libro más solicitado: ")
                    .append(libroMasSolicitado.getTitulo())
                    .append(" - Cantidad de préstamos: ")
                    .append(libroMasSolicitado.getCantiddadPrestamos())
                    .append("\n");
        } else {
            informe.append("Libro más solicitado: No hay préstamos registrados.\n");
        }

        informe.append("Cantidad total de préstamos históricos: ")
                .append(repositorioPrestamos.cantidad())
                .append("\n");

        return ArchivoUtil.guardarTexto(informe.toString(), rutaArchivo);
    }

    public boolean guardarDatos() {
        boolean librosGuardados = ArchivoUtil.guardarLista(repositorioLibros.listar(), ARCHIVO_LIBROS);
        boolean sociosGuardados = ArchivoUtil.guardarLista(repositorioSocios.listar(), ARCHIVO_SOCIOS);
        boolean prestamosGuardados = ArchivoUtil.guardarLista(repositorioPrestamos.listar(), ARCHIVO_PRESTAMOS);

        return librosGuardados && sociosGuardados && prestamosGuardados;
    }

    public void cargarDatos() {
        ArrayList<Libro> libros = ArchivoUtil.cargarLista(ARCHIVO_LIBROS);
        ArrayList<Socio> socios = ArchivoUtil.cargarLista(ARCHIVO_SOCIOS);
        ArrayList<Prestamo> prestamos = ArchivoUtil.cargarLista(ARCHIVO_PRESTAMOS);

        repositorioLibros.reemplazarLista(libros);
        repositorioSocios.reemplazarLista(socios);
        repositorioPrestamos.reemplazarLista(prestamos);

        sincronizarDisponibilidadLibros();
        actualizarProximoIdPrestamo();
    }

    private void sincronizarDisponibilidadLibros() {
        for (Libro libro : repositorioLibros.listar()) {
            libro.setDisponible(true);
        }

        for (Prestamo prestamo : repositorioPrestamos.listar()) {
            if (prestamo.isActivo()) {
                Libro libroRegistrado = buscarLibroPorCodigo(prestamo.getLibro().getCodigo());

                if (libroRegistrado != null) {
                    libroRegistrado.setDisponible(false);
                }
            }
        }
    }

    private void actualizarProximoIdPrestamo() {
        int maximo = 0;

        for (Prestamo prestamo : repositorioPrestamos.listar()) {
            if (prestamo.getIdPrestamo() > maximo) {
                maximo = prestamo.getIdPrestamo();
            }
        }

        proximoIdPrestamo = maximo + 1;
    }
}