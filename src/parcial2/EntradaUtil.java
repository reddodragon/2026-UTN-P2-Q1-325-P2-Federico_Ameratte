
package parcial2;

import java.util.Scanner;

public class EntradaUtil {

    public static int leerEntero(Scanner scanner, String mensaje) {
        int numero = 0;
        boolean valido = false;

        while (!valido) {
            try {
                System.out.print(mensaje);
                String entrada = scanner.nextLine();
                numero = Integer.parseInt(entrada);
                valido = true;

            } catch (NumberFormatException e) {
                System.out.println("Debe ingresar un número entero válido.");
            }
        }

        return numero;
    }

    public static int leerEnteroMayorACero(Scanner scanner, String mensaje) {
        int numero;

        do {
            numero = leerEntero(scanner, mensaje);

            if (numero <= 0) {
                System.out.println("El número debe ser mayor a cero.");
            }

        } while (numero <= 0);

        return numero;
    }

    public static String leerTextoNoVacio(Scanner scanner, String mensaje) {
        String texto;

        do {
            System.out.print(mensaje);
            texto = scanner.nextLine().trim();

            if (texto.isEmpty()) {
                System.out.println("El dato no puede estar vacío.");
            }

        } while (texto.isEmpty());

        return texto;
    }
}