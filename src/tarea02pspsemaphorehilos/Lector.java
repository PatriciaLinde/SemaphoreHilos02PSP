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
public class Lector {
    private Semaphore semaphore;

    public Lector(Semaphore semaphore) {
        this.semaphore = semaphore;
    }
     public void run(){
    
        System.out.println("El Hilo "+ Thread.currentThread().getName()+"esta leyendo");
        
        try {
            sleep(300);
        } catch (InterruptedException ex) {
           ex.getMessage();
        }
        System.out.println("El Hilo "+Thread.currentThread().getName()+ "ha terminado de leer.");
    }
    
  
}
