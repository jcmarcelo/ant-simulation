package pack.hormiguero;

import static java.lang.Thread.sleep;
import java.util.ArrayList;
import java.util.Random;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JButton;
import javax.swing.JTextField;

public class HiloInicio extends Thread{
    
        private ArrayList<Hormiga_Obrera> fuera;
        private ArrayList<Object> hormigas;
        private ArrayList<Object> zona_comida;
        private ArrayList<Hormiga_Soldado> zona_instruccion;
        private ArrayList<Hormiga_Obrera> almacen_comida;
        private ArrayList<Hormiga_Cria> refugio;
        private ArrayList<Object> zona_descanso;
        
    private    JTextField hormigas_Fuera = new JTextField();
    private    JTextField h_Almacen = new JTextField();
    private    JTextField h_Zcomida = new JTextField();
    private    JTextField h_Instruccion = new JTextField();
    private    JTextField h_Descanso = new JTextField();
    private    JTextField h_Zonacomer = new JTextField();
    private    JTextField h_Refugio = new JTextField();
    private    JTextField unidad_Comida_almacen = new JTextField();
    private    JTextField unidad_Comida_comedor = new JTextField();
    JButton pausar =new JButton();
    JButton reanudar =new JButton();
    JButton danger =new JButton();
    private Pausar_Reanudar p = new Pausar_Reanudar();
    private Amenaza a;
    
    public HiloInicio(ArrayList<Hormiga_Obrera> fuera,ArrayList<Object> hormigas,ArrayList<Object> zona_comida,ArrayList<Hormiga_Soldado> zona_instruccion,ArrayList<Hormiga_Obrera> almacen_comida,ArrayList<Hormiga_Cria> refugio,ArrayList<Object> zona_descanso,JTextField jt1,JTextField jt2, JTextField jt3, JTextField jt4, JTextField jt5, JTextField jt6, JTextField jt7, JTextField jt8, JTextField jt9, JButton b1,JButton b2,JButton b3, Pausar_Reanudar p,Amenaza a) {
        this.hormigas_Fuera=jt1;
        this.h_Almacen=jt2;
        this.h_Zcomida=jt3;
        this.h_Instruccion=jt4;
        this.h_Descanso=jt5;
        this.h_Zonacomer=jt6;
        this.h_Refugio=jt7;
        this.unidad_Comida_almacen=jt8;
        this.unidad_Comida_comedor=jt9;
        this.danger=b1;
        this.pausar=b2;
        this.reanudar=b3;
        this.p=p;
        this.a=a;
        this.fuera=fuera;
        this.hormigas=hormigas;
        this.zona_comida=zona_comida;
        this.zona_instruccion=zona_instruccion;
        this.almacen_comida=almacen_comida;
        this.refugio=refugio;
        this.zona_descanso=zona_descanso;
    }
    public void run (){

        
        a.setRefugio(refugio);
        a.setH_7(h_Refugio);
        Colonia col = new Colonia(fuera,hormigas,zona_comida,zona_instruccion,almacen_comida,refugio,zona_descanso,hormigas_Fuera,h_Almacen,h_Zcomida,h_Instruccion,h_Descanso,h_Zonacomer,h_Refugio,unidad_Comida_almacen,unidad_Comida_comedor,danger,pausar,reanudar,p,a);
        int contadorObreras = 0;
        int contadorSoldados = 0;
        int contadorCrias = 0;
        

        for (int i = 1; i <= 100; i++) {
            if (i % 3 == 0) {
                
                Hormiga_Obrera obrera = new Hormiga_Obrera("HO" + (contadorObreras + 1), 0, 0, col,p);
                Random aleatorio = new Random();
                int num = aleatorio.nextInt(3501) + 800;
                try {
                    sleep(num);
                } catch (InterruptedException ex) {
                    Logger.getLogger(HiloInicio.class.getName()).log(Level.SEVERE, null, ex);
                }
                obrera.start();
                contadorObreras++;
                
                // Crear una hormiga soldado
                Hormiga_Soldado soldado = new Hormiga_Soldado("HS" + (contadorSoldados + 1), 0, col,p);
                Random aleatorio2 = new Random();
                int num2 = aleatorio.nextInt(3501) + 800;
                try {
                    sleep(num);
                } catch (InterruptedException ex) {
                    Logger.getLogger(HiloInicio.class.getName()).log(Level.SEVERE, null, ex);
                }
                soldado.start();
                contadorSoldados++;

                // Crear una hormiga crÃ­a
                Hormiga_Cria cria = new Hormiga_Cria("HC" + (contadorCrias + 1), 0, a, col,p);
                Random aleatorio3 = new Random();
                int num3 = aleatorio.nextInt(3501) + 800;
                try {
                    sleep(num);
                } catch (InterruptedException ex) {
                    Logger.getLogger(HiloInicio.class.getName()).log(Level.SEVERE, null, ex);
                }
                cria.start();
                contadorCrias++;
            } else {
                // Crear una hormiga obrera
                Hormiga_Obrera obrera = new Hormiga_Obrera("HO" + (contadorObreras + 1), 0, 0, col,p);
                Random aleatorio = new Random();
                int num = aleatorio.nextInt(3501) + 800;
                try {
                    sleep(num);
                } catch (InterruptedException ex) {
                    Logger.getLogger(HiloInicio.class.getName()).log(Level.SEVERE, null, ex);
                }
                obrera.start();
                contadorObreras++;
            }
        }

    }
    
    
    
}