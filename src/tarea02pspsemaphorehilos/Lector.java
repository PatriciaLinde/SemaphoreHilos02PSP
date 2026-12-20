/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tarea02pspsemaphorehilos;

import static java.lang.Thread.sleep;
import java.util.concurrent.Semaphore;

/**
 *
 * @author Patricia
 */


public class Lector extends  Thread{
    private static final int PERMISOS_LECTOR = 1;
    private Semaphore semaphore;

    public Lector( String nombre ,Semaphore s) {
        super(nombre);//recoge nombre del extens
        this.semaphore = s;
    }
     @Override
public void run() {

    System.out.println(getName() + " está intentando leer");

    try {
        semaphore.acquire(PERMISOS_LECTOR);

        try {
            System.out.println(getName() + " está leyendo");

            sleep(300);

        } finally {
            semaphore.release(PERMISOS_LECTOR);
        }

        System.out.println(getName() + " ha terminado de leer.");

    } catch (InterruptedException ex) {
        System.out.println(getName() + " ha sido interrumpido.");
     
    }
}
    
  
}
