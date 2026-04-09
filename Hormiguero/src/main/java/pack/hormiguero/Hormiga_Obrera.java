
package pack.hormiguero;

import java.util.logging.Level;
import log.Logger;


public class Hormiga_Obrera extends Thread{
    private String id_hormiga;
    private int unidades_comida;
    private int iteracion;
    private Colonia colonia;
    private static final log.Logger logger = log.Logger.getInstance();
    private Pausar_Reanudar p = new Pausar_Reanudar();
    
    public Hormiga_Obrera(String id_hormiga, int unidades_comida, int iteracion,Colonia col, Pausar_Reanudar p) {
        this.id_hormiga = id_hormiga;
        this.unidades_comida = unidades_comida;
        this.iteracion = iteracion;
        this.colonia=col;
        this.p=p;
    }
    public void run() {
        //System.out.println("Obrera   " + id_hormiga + "   creada");
        logger.log("Obrera   " + id_hormiga + "   creada");
        try {
            colonia.entrarColonia(this);
            p.comprobar();
            while (true) {
                String id_int = id_hormiga.substring(2);
                int id = Integer.parseInt(id_int);
                if (iteracion < 10) {
                    if (id % 2 != 0) {
                        colonia.salirColonia(this);
                        unidades_comida = 5;
                        colonia.entrarColonia(this);
                        sleep(4000);
                        
                        colonia.almacenComida(this);
                        iteracion++;
                    } else {
                        colonia.almacenComida(this);
                        colonia.comedor(this);
                        iteracion++;
                    }
                } else {
                    //iteracion = 0;
                    colonia.comedor(this);
                    sleep(3000);
                    colonia.descanso(this);
                }
            }
        } catch (InterruptedException ex) {
            logger.log("Error al ejecutar la hormiga");
        }
    }

    public String getId_hormiga() {
        return id_hormiga;
    }

    public void setId_hormiga(String id_hormiga) {
        this.id_hormiga = id_hormiga;
    }

    public int getUnidades_comida() {
        return unidades_comida;
    }

    public void setUnidades_comida(int unidades_comida) {
        this.unidades_comida = unidades_comida;
    }

    public int getIteracion() {
        return iteracion;
    }

    public void setIteracion(int iteracion) {
        this.iteracion = iteracion;
    }

}
