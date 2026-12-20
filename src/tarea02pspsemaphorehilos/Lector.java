
package tarea02pspsemaphorehilos;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.concurrent.Semaphore;

/**
 *
 * @author Patricia
 */
public class Lector extends Thread {

    private static final int PERMISOS_LECTOR = 1;

    private Semaphore semaphore;
    private String pais;
    private File fichero; // Acceso al fichero

    // Constructor
    public Lector(String nombre, Semaphore s, String pais, File fichero) {
        super(nombre);
        this.semaphore = s;
        this.pais = pais;
        this.fichero = fichero;
    }

    @Override
    public void run() {

        System.out.println(getName() + " está intentando leer");

        try {
            semaphore.acquire(PERMISOS_LECTOR);

            try {
                System.out.println(getName() + " está leyendo");

                sleep(300);

                boolean encontrado = false;

                try (BufferedReader br = new BufferedReader(new FileReader(fichero))) {

                    String linea;

                    while ((linea = br.readLine()) != null) {

                        String[] datosPaisCapital = linea.split(":");

                        if (datosPaisCapital[0].equals(pais)) {

                            encontrado = true;

                            System.out.println("País encontrado: "
                                    + datosPaisCapital[0]
                                    + " - Capital: "
                                    + datosPaisCapital[1]);

                            break;
                        }
                    }
                }

                if (!encontrado) {
                    System.out.println("El país " + pais + " no existe en el fichero.");
                }

            } finally {
                semaphore.release(PERMISOS_LECTOR);
            }

            System.out.println(getName() + " ha terminado de leer.");

        } catch (InterruptedException ex) {
            System.out.println(getName() + " ha sido interrumpido.");

        } catch (IOException ex) {
            System.out.println("Error al leer el fichero: " + ex.getMessage());
        }
    }
}

