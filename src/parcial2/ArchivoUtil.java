
package parcial2;

import java.io.BufferedWriter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;


public class ArchivoUtil {

    public static <T> boolean guardarLista(ArrayList<T> lista, String rutaArchivo) {
        try {
            ObjectOutputStream salida = new ObjectOutputStream(new FileOutputStream(rutaArchivo));

            salida.writeObject(lista);

            salida.close();

            return true;

        } catch (IOException e) {
            System.out.println("Error al guardar archivo: " + e.getMessage());
            return false;
        }
    }

    @SuppressWarnings("unchecked")
    public static <T> ArrayList<T> cargarLista(String rutaArchivo) {
        try {
            ObjectInputStream entrada = new ObjectInputStream(new FileInputStream(rutaArchivo));

            ArrayList<T> lista = (ArrayList<T>) entrada.readObject();

            entrada.close();

            return lista;

        } catch (IOException e) {
            System.out.println("No se pudo cargar el archivo " + rutaArchivo + ": " + e.getMessage());
            return new ArrayList<>();

        } catch (ClassNotFoundException e) {
            System.out.println("No se encontró la clase al cargar archivo: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    public static boolean guardarTexto(String texto, String rutaArchivo) {
        try {
            BufferedWriter escritor = new BufferedWriter(new FileWriter(rutaArchivo));

            escritor.write(texto);

            escritor.close();

            return true;

        } catch (IOException e) {
            System.out.println("Error al guardar reporte: " + e.getMessage());
            return false;
        }
    }
}