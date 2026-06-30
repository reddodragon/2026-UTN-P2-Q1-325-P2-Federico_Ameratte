
package parcial2;

import java.io.Serializable;

public class Libro implements Serializable {
    
    private String codigo;
    private String titulo;
    private String autor;
    private int anioPublicacion;
    private boolean disponible;
    private int cantidadPrestamo;
    
    public Libro(String codigo, String titulo, String autor, int anioPublicacion, int cantidadPrestamo) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.autor = autor;
        this.anioPublicacion = anioPublicacion;
        this.disponible = true;
        this.cantidadPrestamo = 0;
    }
    
    public String getCodigo(){
        return codigo;
    }
    
    public String getTitulo(){
        return titulo;
    }
    
    public String getAutor(){
        return autor;
    }
    
    public int getAniopublicacion(){
        return anioPublicacion;
    }
    
    public boolean getDisponible(){
        return disponible;
    }
    
    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }
    
    
    public int getCantiddadPrestamos(){
        return cantidadPrestamo;
    }
    
    public void incremetarCantidadPrestamos(){
        this.cantidadPrestamo++;
    }
    
    @Override
    public boolean equals (Object obj){
        if (obj instanceof Libro){
            Libro otro = (Libro) obj;
            return this.getCodigo().equals(otro.codigo);
        }
        return false;
    }
    
    @Override
    public int hashCode(){
        return codigo.hashCode();
    }
    
    @Override
    public String toString(){
        String estado;
        if (disponible) {
            estado = "Disponible";
        } else {
            estado = "No disponible";
        }

        return "Código: " + codigo
                + " | Título: " + titulo
                + " | Autor: " + autor
                + " | Año: " + anioPublicacion
                + " | Estado: " + estado;
    
    }
    
}
