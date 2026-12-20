/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tarea02pspsemaphorehilos;

import java.util.concurrent.Semaphore;

/**
 *
 * @author Patricia
 */
public class Tarea02pspSemaphoreHilos {

    /**
     * @param args the command line arguments
     */
    public static final int MAX_ESCRITORES = 3;
    public static final int MAX_LECTORES = 4;

    public static final int MAX_PERMISOS = 4;

    public static void main(String[] args) {

        Semaphore semaphore = new Semaphore(MAX_PERMISOS);

        for (int i = 0; i < MAX_ESCRITORES; i++) {
            Escritor e = new Escritor("ESCRITOR " + i, semaphore);
            e.start();

        }
         for (int i = 0; i < MAX_LECTORES; i++) {
            Lector l = new Lector("LECTOR " + i, semaphore);
            l.start();

        }
        
        
    }

}
