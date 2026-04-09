/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package rmi;

import pack.hormiguero.Interfaz;

/**
 *
 * @author juanq
 */
public class Servidor {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws InterruptedException {
        // TODO code application logic here
        Interfaz i =new Interfaz();
        ServidorHilo hilo =new ServidorHilo(i);
        hilo.start();
    }
    
}
