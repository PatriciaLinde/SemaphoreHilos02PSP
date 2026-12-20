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
public class Escritor  extends Thread{
     
    private Semaphore semaphore;

    public Escritor(Semaphore semaphore) {
        this.semaphore = semaphore;
    }
    
   @Override
    public void run(){
    
        System.out.println("El Hilo "+ Thread.currentThread().getName()+"esta escribiendo");
        
        try {
            sleep(300);
        } catch (InterruptedException ex) {
           ex.getMessage();
        }
        System.out.println("El Hilo "+Thread.currentThread().getName()+ "ha terminado de escribir.");
    }
    
    
}
