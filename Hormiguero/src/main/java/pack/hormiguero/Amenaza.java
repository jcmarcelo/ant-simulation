package pack.hormiguero;


import java.util.ArrayList;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import javax.swing.JTextField;

public class Amenaza {
    private boolean activa = false;
    private Lock cerrojo = new ReentrantLock();
    private Condition condicion = cerrojo.newCondition();
    private ArrayList<Hormiga_Cria> refugio = new ArrayList<>();
    private JTextField  h_7;
    private ScheduledExecutorService executorService = Executors.newSingleThreadScheduledExecutor();

    
    public void comprobarHormigasCria(Hormiga_Cria hormiga) throws InterruptedException {
        try {
            cerrojo.lock();
            while (activa) {
                try {
                    refugio.add(hormiga);
                    mostrar_refugio(refugio);
                    condicion.await();
                } catch (InterruptedException e) {
                    // Manejar la interrupción
                }
            } 
            refugio.remove(hormiga);
            mostrar_refugio(refugio);
        } finally {
            cerrojo.unlock();
        }
    }
    public synchronized void mostrar_refugio(ArrayList<Hormiga_Cria> hc){
        ArrayList<String> ids = new ArrayList();
        for (int i=0; i<refugio.size();i++){
           ids.add(refugio.get(i).getId_hormiga());
        }
        h_7.setText(ids.toString());
    }
    
    public void activarAmenaza() {
        try {
            cerrojo.lock();
            activa = true;
            executorService.schedule(() -> desactivarAmenaza(), 30, TimeUnit.SECONDS);
        } finally {
            cerrojo.unlock();
        }
    }

    public void desactivarAmenaza() {
        try {
            cerrojo.lock();
            activa = false;
            condicion.signalAll();
        } finally {
            cerrojo.unlock();
        }
    }

    public void setRefugio(ArrayList<Hormiga_Cria> refugio) {
        this.refugio = refugio;
    }

    public void setH_7(JTextField h_7) {
        this.h_7 = h_7;
    }
    
}
