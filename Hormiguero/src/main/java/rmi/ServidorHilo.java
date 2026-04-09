/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rmi;

import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import pack.hormiguero.Interfaz;

/**
 *
 * @author juanq
 */
public class ServidorHilo extends Thread{
    private Interfaz igrafica;
    
    public ServidorHilo (Interfaz i){
        this.igrafica = i;
    }
    
    public Interfaz getInterfaz(){//metodo ejecutado en ObjetoRMI
        return igrafica;
    }
    /**
     * @param args the command line arguments
     */
    public void run() {
        // TODO code application logic here
        try

        {
            ObjetoRMI obj = new ObjetoRMI(); //Crea una instancia del objeto que implementa la interfaz, como objeto a registrar
            obj.verServidor(this);
            Registry registry = LocateRegistry.createRegistry(1099); //Arranca rmiregistry local en el puerto 1099
            Naming.rebind("//localhost/ObjetoRMI",obj);   //rebind sólo funciona sobre una url del equipo local
            System.out.println("El ObjetoRMI ha quedado registrado");
        }
        catch (Exception e)
        {
            System.out.println(" Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
