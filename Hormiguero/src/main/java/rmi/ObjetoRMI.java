/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rmi;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.ArrayList;
import pack.hormiguero.*;
;

/**
 *
 * @author Usuario
 */

public class ObjetoRMI extends UnicastRemoteObject implements InterfazRemota{
    
    private ServidorHilo serv;
    public void verServidor(ServidorHilo serv){
        this.serv=serv;
    }
    public ObjetoRMI() throws RemoteException{ //contructor del objeto RMI
        
    }
    
    public int getObrerasFuera() throws RemoteException{
        Interfaz inter = serv.getInterfaz();
        return inter.hormigasFuera();
    }
    
    public int getObrerasDentro()throws RemoteException{
        Interfaz inter = serv.getInterfaz();
        return inter.hormigasDentro();
    }
    
    public int getSoldadoInstruccion()throws RemoteException{
        Interfaz inter = serv.getInterfaz();
        return inter.hormigasIntruccion();
    }
    
    public int getCriasComiendo()throws RemoteException{
        Interfaz inter = serv.getInterfaz();
        
        return inter.hormigasCriasComiendo();
    }
    
    public int getCriasRefugio()throws RemoteException{
        Interfaz inter = serv.getInterfaz();
        return inter.hormigasCriaRefugio();
    }
}
