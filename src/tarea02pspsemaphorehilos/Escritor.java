/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tarea02pspsemaphorehilos;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.concurrent.Semaphore;

/**
 *
 * @author Patricia
 */
public class Escritor extends Thread {

    private Semaphore semaphore;
    private String pais;
    private String capital;
    private File fichero;

    
    public Escritor(String nombre, Semaphore s, String pais, String capital, File f) {
        super(nombre);
        this.semaphore = s;
        this.pais = pais;
        this.capital = capital;

        this.fichero = f;
    }

  @Override
public void run() {
    System.out.println(getName() + " está intentando escribir.");

    try {
        //  permisos para obtener acceso exclusivo al fichero.
        semaphore.acquire(Tarea02pspSemaphoreHilos.MAX_PERMISOS);

        try {
            System.out.println(getName() + ": Escribiendo");

            boolean existe = false;

            // Primero comprobamos si el país ya está en el fichero.
            try (BufferedReader br = new BufferedReader(new FileReader(fichero))) {

                String linea;

                while ((linea = br.readLine()) != null) {
                    String[] datosPaisCapitales = linea.split(":");

                    if (datosPaisCapitales[0].equals(pais)) {
                        existe = true;
                        break;
                    }
                }
            }

            // Si el país no existe, lo añadimos al fichero.
            if (!existe) {

                try (FileWriter fw = new FileWriter(fichero, true)) {
                    sleep(400); // Simulamos el tiempo de escritura.

                    fw.write(pais + ":" + capital + System.lineSeparator());
                }

                System.out.println(getName() + " ha añadido " + pais + ":" + capital);

            } else {
                System.out.println("El país " + pais + " ya existe en el fichero.");
            }

        } catch (IOException ex) {
            System.out.println("Error al acceder al fichero: " + ex.getMessage());

        } finally {
            // Libera todos los permisos cuando termina la escritura.
            semaphore.release(Tarea02pspSemaphoreHilos.MAX_PERMISOS);
        }

    } catch (InterruptedException ex) {
        System.out.println("El hilo " + getName() + " ha sido interrumpido.");
    }
}
    }
