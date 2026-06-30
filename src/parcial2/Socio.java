
package parcial2;

public class Socio extends Persona {
    
    private String email;
    
    public Socio(String dni, String nombre, String apellido, String email){
        super(dni, nombre, apellido);
        this.email = email;
    }
    
    public String getemail(){
        return email;
    }
    
    @Override
    public boolean equals (Object obj){
        if (obj instanceof Socio){
            Socio otro = (Socio) obj;
            return this.getDni().equals(otro.getDni());
        }
        return false;
    }
    
    @Override
    public int hashCode(){
        return getDni().hashCode();
    }
    
    @Override
    public String toString(){
        return super.toString() + " - Email: " + email;
        
    }
}
