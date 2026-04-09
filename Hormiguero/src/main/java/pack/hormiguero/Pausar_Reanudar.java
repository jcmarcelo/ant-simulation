
package pack.hormiguero;

import static java.lang.Thread.sleep;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Pausar_Reanudar {
    boolean cerrar = false;
    private Lock cerrojo = new ReentrantLock();
    private Condition condicion = cerrojo.newCondition();
    boolean amenaza = false;
 
    public void comprobar() {
        try {
            cerrojo.lock();
            while (cerrar) {
                try {
                    condicion.await();
                } catch (InterruptedException ie) {
                }
            }
        } finally {
            cerrojo.unlock();
        }
    }
    public void pausar() {
        try {
            cerrojo.lock();
            cerrar = false; 
            condicion.signalAll();
        } finally {
            cerrojo.unlock();
        }
    }
    public void reanudar() {
        try {
            cerrojo.lock();
            cerrar = true;
        } finally {
            cerrojo.unlock();
        }
    }
    /*public void comprobarAmenaza() {
        try {
            cerrojo.lock();
            while (amenaza) {
                try {
                    sleep(30000);
                } catch (InterruptedException ie) {
                }
            }
            condicion.signalAll();
        } finally {
            cerrojo.unlock();
        }
    }
    public void setAmenaza(boolean amenaza) {
        this.amenaza = amenaza;
    }*/
     
    
}
