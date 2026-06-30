
package parcial2;

import java.io.Serializable;
import java.time.LocalDate;
 
public class Prestamo implements Serializable {
    
    private int idPrestamo;
    private Libro libro;
    private Socio socio;
    private LocalDate fechaPrestamo;
    private LocalDate fechaDevolucion;
    private boolean activo;
    
    public Prestamo(int idPrestamo, Libro libro, Socio socio, boolean activo){
        this.idPrestamo = idPrestamo;
        this.libro = libro;
        this.socio = socio;
        this.fechaPrestamo = LocalDate.now();
        this.fechaDevolucion = null;
        this.activo = true;
    }
    
    public int getIdPrestamo(){
        return idPrestamo;
    }
    
    public Libro getLibro(){
        return libro;
    }
    
    public Socio getSocio(){
        return socio;
    }
    
    public LocalDate getFechaPrestamo() {
        return fechaPrestamo;
    }

    public LocalDate getFechaDevolucion() {
        return fechaDevolucion;
    }
    
    public boolean isActivo(){
        return activo;
    }
    
    public void registrarDevoliciones() {
        this.fechaDevolucion = LocalDate.now();
        this.activo = false;
        this.libro.setDisponible(true);
    }
    
    @Override
    public String toString() {
        String estado;
        String devolucion;

        if (activo) {
            estado = "Activo";
        } else {
            estado = "Finalizado";
        }

        if (fechaDevolucion == null) {
            devolucion = "Sin devolver";
        } else {
            devolucion = fechaDevolucion.toString();
        }

        return "ID: " + idPrestamo
                + " | Socio: " + socio.getNombre() + " " + socio.getApellido()
                + " | DNI: " + socio.getDni()
                + " | Libro: " + libro.getTitulo()
                + " | Fecha préstamo: " + fechaPrestamo
                + " | Fecha devolución: " + devolucion
                + " | Estado: " + estado;
    }

}
