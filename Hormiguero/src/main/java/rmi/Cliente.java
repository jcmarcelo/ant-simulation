/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package rmi;

import java.rmi.Naming;
import java.rmi.NotBoundException;

/**
 *
 * @author Usuario
 */
public class Cliente {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args){
        // TODO code application logic here
        try{
            InterfazCliente cliente=new InterfazCliente();
           
            cliente.setVisible(true); //hacemos visible la interfaz correspondiente al cliente
            InterfazRemota obj = (InterfazRemota) Naming.lookup("//127.0.0.1/ObjetoRMI"); //creamos un objeto de InterfaceGasolinera y buscamos el objeto en el servidor local, que tiene que estar en ejecución
            while(true){
                int fuera=obj.getObrerasFuera();
                int dentro=obj.getObrerasDentro();
                int soldado=obj.getSoldadoInstruccion();
                int cria=obj.getCriasComiendo();
                int refugio=obj.getCriasRefugio();
                cliente.obrerasFuera(fuera);
                cliente.obrerasDentro(dentro);
                cliente.soldadoIntruccion(soldado);
                cliente.criasComer(cria);
                cliente.criasRefugio(refugio);
            }
        }catch (Exception e) {
            System.out.println("Excepción : " + e.getMessage());
            e.printStackTrace();
        }}
    
}
