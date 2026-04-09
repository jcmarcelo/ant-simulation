/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package rmi;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.ArrayList;

import pack.hormiguero.*;
/**
 *
 * @author Usuario
 */
public interface InterfazRemota extends Remote{
    int getObrerasFuera() throws RemoteException;
    int getObrerasDentro() throws RemoteException;
    int getSoldadoInstruccion() throws RemoteException;
    int getCriasComiendo() throws RemoteException;
    int getCriasRefugio() throws RemoteException;
}
