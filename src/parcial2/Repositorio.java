
package parcial2;

import java.io.Serializable;
import java.util.ArrayList;


public class Repositorio<T> implements Serializable {
    
    private ArrayList<T> elementos;
    
    public Repositorio (){
        this.elementos = new ArrayList<>();
        
    }

    public boolean agregar(T objeto) {
        if (!elementos.contains(objeto)) {
            elementos.add(objeto);
            return true;
        }
        return false;
    }

    public ArrayList<T> listar() {
        return elementos;
    }

    public T buscar(T objeto) {
        int indice = elementos.indexOf(objeto);

        if (indice >= 0) {
            return elementos.get(indice);
        }

        return null;
    }

    public boolean eliminar(T objeto) {
        return elementos.remove(objeto);
    }

    public void reemplazarLista(ArrayList<T> nuevaLista) {
        this.elementos = nuevaLista;
    }
    
    public int cantidad(){
        return elementos.size();
    }
    
}
