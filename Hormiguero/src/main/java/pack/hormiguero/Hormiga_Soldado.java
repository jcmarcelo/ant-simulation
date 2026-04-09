
package pack.hormiguero;

import log.Logger;

public class Hormiga_Soldado extends Thread{
    private String id_hormiga;
    private int iteracion;
    private Colonia colonia;
    private static final log.Logger logger = log.Logger.getInstance();
    private Pausar_Reanudar p = new Pausar_Reanudar();
    
    public Hormiga_Soldado(String id_hormiga, int iteracion,Colonia col, Pausar_Reanudar p) {
        this.id_hormiga = id_hormiga;
        this.iteracion = iteracion;
        this.colonia=col;
        this.p=p;
    }
    public void run (){
        //System.out.println("Soldado   "+id_hormiga+"   creada");
        logger.log("Soldado   " + id_hormiga + "   creada");
            try {
                colonia.entrarColonia(this);
                p.comprobar();
                while(true){
                    colonia.instruccion(this);//instrucción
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

    public int getIteracion() {
        return iteracion;
    }

    public void setIteracion(int iteracion) {
        this.iteracion = iteracion;
    }

   
}
