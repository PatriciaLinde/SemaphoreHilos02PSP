/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tarea02pspsemaphorehilos;

import java.util.concurrent.Semaphore;

/**
 *
 * @author Patricia
 */
public class Escritor extends Thread {

    private Semaphore semaphore;

    public Escritor(String nombre, Semaphore s) {
        super(nombre);
        this.semaphore = s;
    }

   
    @Override
    public void run() {
 // System.out.println("El Hilo "+ Thread.currentThread().getName()+"esta escribiendo");
 //con super nombre getnombre me da el extend thread
        System.out.println(getName() + " está intentando escribir.");

        try {
            // permisos para obtener acceso exclusivo al fichero.
            semaphore.acquire(Tarea02pspSemaphoreHilos.MAX_PERMISOS);

            try {
                System.out.println(getName() + ": Escribiendo");

                sleep(400);

            } finally {
                // Libera todos los permisos cuando termina la escritura.
                semaphore.release(Tarea02pspSemaphoreHilos.MAX_PERMISOS);
            }

            System.out.println(getName() + " ha terminado de escribir.");

        } catch (InterruptedException ex) {
            System.out.println("El hilo " + getName() + " ha sido interrumpido.");
        }
    }

}
