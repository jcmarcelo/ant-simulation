
package pack.hormiguero;


import static java.lang.Thread.sleep;
import java.util.Random;
import log.Logger;

public class Hormiga_Cria extends Thread{
    private String id_hormiga;
    private int iteracion;
    private boolean amenaza;
    private Colonia colonia;
    private static final log.Logger logger = log.Logger.getInstance();
    private Pausar_Reanudar p = new Pausar_Reanudar();
    private Amenaza a;
    
    public Hormiga_Cria(String id_hormiga, int iteracion,Amenaza a, Colonia col, Pausar_Reanudar p) {
        this.id_hormiga = id_hormiga;
        this.iteracion = iteracion;
        this.amenaza = amenaza;
        this.colonia= col;
        this.p=p;
        this.a=a;
    }
    public void run (){
         //System.out.println("Cria   "+id_hormiga+"   creada");
         logger.log("Cria   " + id_hormiga + "   creada");
         try {
            colonia.entrarColonia(this);
            while (true){
                if (!amenaza){
                    colonia.comedor(this);
                    Random aleatorio = new Random();
                    int num = aleatorio.nextInt(800) + 700;
                    sleep(num);
                    colonia.descanso(this);
                }
                //colonia.refugio(this);

            }
            
        } catch (InterruptedException ex) {
            logger.log("Error al ejecutar la hormiga");
        }
    }
    public boolean verAmenaza() {
        if (amenaza){
            return true;
        }
        else {
            return false;
        }
    }
    public String getId_hormiga() {
        return id_hormiga;
    }

    public Amenaza getA() {
        return a;
    }

    public void setId_hormiga(String id_hormiga) {
        this.id_hormiga = id_hormiga;
    }

    public int getIteracion() {
        return iteracion;
    }

    public void setIteracion(int iteracion) {
        this.iteracion = iteracion;
    }

    public boolean isAmenaza() {
        return amenaza;
    }

    public void setAmenaza(boolean amenaza) {
        this.amenaza = amenaza;
    }

}
