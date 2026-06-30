
package parcial2;

import java.io.Serializable;

public abstract class Persona implements Serializable {

    private String dni;
    private String nombre;
    private String apellido;

    public Persona(String dni, String nombre, String apellido) {
        this.dni = dni;
        this.nombre = nombre;
        this.apellido = apellido;
    }

    public String getDni() {
        return dni;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }



    @Override
    public String toString() {
        return nombre + " " + apellido + " - DNI: " + dni ;
    }
}
