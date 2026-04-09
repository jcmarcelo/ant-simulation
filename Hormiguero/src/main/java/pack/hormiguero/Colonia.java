package pack.hormiguero;

import static java.lang.Thread.sleep;
import java.util.ArrayList;
import java.util.Random;
import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import javax.swing.JButton;
import javax.swing.JTextField;
import log.Logger;


public class Colonia {
    
    
    private ArrayList<Object> hormigas; 
    private ArrayList<Object> zona_comida;
    private ArrayList<Hormiga_Soldado> zona_instruccion;
    private ArrayList<Hormiga_Obrera> almacen_comida;
    private ArrayList<Hormiga_Cria> refugio;
    private ArrayList<Object> zona_descanso;
    private ArrayList<Hormiga_Obrera> fuera;
    
    private boolean activa = false;
    private Lock cerrojo = new ReentrantLock();
    private Condition condicion = cerrojo.newCondition();
    
    ArrayList<Hormiga_Obrera> llevando_comida = new ArrayList<>();
    private int comida_almacen;
    private int comida_comedor;
    private JTextField h_1;
    private JTextField h_2;
    private JTextField h_3;
    private JTextField h_4;
    private JTextField h_5;
    private JTextField h_6;
    private JTextField h_7;
    private JTextField h_8;
    private JTextField h_9;
    private static final Logger logger = Logger.getInstance();
    
    private Lock lock = new ReentrantLock();//Lock para el comedor
    private Condition condicion_comedor = lock.newCondition();
    
    private final ReentrantLock lockA = new ReentrantLock();
    private final Condition comidaDisponible = lock.newCondition();
    private int numHormigasObreras = 0;

    private Semaphore semaforoEntrada;
    private Semaphore semaforoSalida;
    private Semaphore semaforoAlmacen;
    JButton pausar =new JButton();
    JButton reanudar =new JButton();
    JButton danger =new JButton();
    private Pausar_Reanudar p = new Pausar_Reanudar();
    private Amenaza a;
    
    public Colonia(ArrayList<Hormiga_Obrera>fuera, ArrayList<Object> hormigas, ArrayList<Object> zona_comida, ArrayList<Hormiga_Soldado> zona_instruccion, ArrayList<Hormiga_Obrera> almacen_comida, ArrayList<Hormiga_Cria> refugio, ArrayList<Object> zona_descanso, JTextField h1,JTextField h2,JTextField h3,JTextField h4,JTextField h5,JTextField h6,JTextField h7,JTextField h8,JTextField h9,JButton b1, JButton b2, JButton b3,Pausar_Reanudar p, Amenaza a) {
        this.hormigas = hormigas;
        this.zona_comida = zona_comida;
        this.zona_instruccion = zona_instruccion;
        this.almacen_comida = almacen_comida;
        this.refugio = refugio;
        this.zona_descanso = zona_descanso;
        this.fuera=fuera;
        semaforoEntrada = new Semaphore(1); // Solo una hormiga puede entrar a la vez
        semaforoSalida = new Semaphore(2); // Dos hormigas pueden salir simultÃ¡neamente
        semaforoAlmacen = new Semaphore(10); // Maximo 10 hormigas obreras en almacen
        
        comida_almacen=0;
        comida_comedor=0;
        this.h_1=h1;
        this.h_2=h2;
        this.h_3=h3;
        this.h_4=h4;
        this.h_5=h5;
        this.h_6=h6;
        this.h_7=h7;
        this.h_8=h8;
        this.h_9=h9;
        this.danger=b1;
        this.pausar=b2;
        this.reanudar=b3;
        this.p=p;
        this.a=a;
    }
    public synchronized void mostrar_zonaComida (ArrayList<Object> arr){ //duda de como distinguir entre obrera, 
        ArrayList<String> ids = new ArrayList();
            for (int i=0; i<arr.size();i++){
                if(arr.get(i) instanceof Hormiga_Obrera){
                    Hormiga_Obrera obrera = (Hormiga_Obrera) arr.get(i);
                    String id_obrera=obrera.getId_hormiga();
                    ids.add(id_obrera);
                }
                else if(arr.get(i) instanceof Hormiga_Soldado){
                    Hormiga_Soldado soldado = (Hormiga_Soldado) arr.get(i);
                    String id_soldado=soldado.getId_hormiga();
                    ids.add(id_soldado);
                }
                else if(arr.get(i) instanceof Hormiga_Cria){
                    Hormiga_Cria cria = (Hormiga_Cria) arr.get(i);
                    String id_cria= cria.getId_hormiga();
                    ids.add(id_cria);
                }
            }
            h_6.setText(ids.toString());
    }
    public synchronized void mostrar_almacenComida(ArrayList<Hormiga_Obrera>ob){
        ArrayList<String> ids = new ArrayList();
            for (int i=0; i<ob.size();i++){
                ids.add(ob.get(i).getId_hormiga());
            }
            h_2.setText(ids.toString());
    }
    public synchronized void mostrar_llevarComida(ArrayList<Hormiga_Obrera>ob){
        ArrayList<String> ids = new ArrayList();
            for (int i=0; i<ob.size();i++){
                ids.add(ob.get(i).getId_hormiga());
            }
            h_3.setText(ids.toString());
    }
    public  void almacenComida(Hormiga_Obrera obrera) throws InterruptedException {
        semaforoAlmacen.acquire();
        try {
            p.comprobar();
            //System.out.println("Obrera entra a almacen");
            //Hormiga_Obrera obrera = (Hormiga_Obrera) o;
            logger.log("Hormiga obrera entrando al almacen con ID: " + obrera.getId_hormiga());
            String id_int = obrera.getId_hormiga().substring(2);
            int id = Integer.parseInt(id_int);
            if (id % 2 != 0) {

                almacen_comida.add(obrera);
                mostrar_almacenComida(almacen_comida);

                Random aleatorio = new Random();
                int num = aleatorio.nextInt(2000) + 2000;
                sleep(num);
                int unidades = obrera.getUnidades_comida();
                
                comida_almacen += unidades;
 
                String com = String.valueOf(comida_almacen);
                h_9.setText(com);
                logger.log("Unidades disponible de comida en ALMACEN(impar): " + comida_almacen);
                //System.out.println("Unidades disponible de comida en ALMACEN: " + comida_almacen);
                obrera.setUnidades_comida(0);

                almacen_comida.remove(obrera);
                mostrar_almacenComida(almacen_comida);

            } else if (id%2 ==0){
                Random aleatorio = new Random();
                int num = aleatorio.nextInt(1000) + 1000;
                obrera.setUnidades_comida(5);

                almacen_comida.add(obrera);
                mostrar_almacenComida(almacen_comida);
                System.out.println("=============================================");
               
    
                almacen_comida.remove(obrera);
                mostrar_almacenComida(almacen_comida);
 
                int num2 = aleatorio.nextInt(1000) + 2000;
                comida_almacen -= 5;

                llevando_comida.add(obrera);
                mostrar_llevarComida(llevando_comida);
                String com = String.valueOf(comida_almacen);
                h_9.setText(com);
                logger.log("Unidades disponible de comida en ALMACEN(par): " + comida_almacen);
                //System.out.println("Unidades disponible de comida en ALMACEN(par): " + comida_almacen);
                
            }
        } finally {
            semaforoAlmacen.release();

        }
       
    }
  
    public void llevandoComida (Hormiga_Obrera o){
                

                llevando_comida.add(o);
                mostrar_llevarComida(llevando_comida);
                
                Random aleatorio = new Random();
                int num2 = aleatorio.nextInt(1000) + 2000;
                comida_almacen -= 5;
                
                llevando_comida.add(o);
                mostrar_llevarComida(llevando_comida);
                
    }
    public  void  comedor (Object o) throws InterruptedException {           
        lock.lock();
        
        try {
            p.comprobar();
            if (o instanceof Hormiga_Obrera) {
                //System.out.println("Hormiga obrera y estoy comiendo");
                Hormiga_Obrera obrera = (Hormiga_Obrera) o;
                logger.log("Hormiga obrera con ID: " + obrera.getId_hormiga() + " esta en el COMEDOR");
                String id_int = obrera.getId_hormiga().substring(2);
                int id = Integer.parseInt(id_int);
                if(id%2==0 && obrera.getIteracion()<=10){    //esta trabajando 
                    logger.log("Hormiga obrera con ID: " + obrera.getId_hormiga()+ " esta dejando la comida en el COMEDOR");

                    comida_comedor+=obrera.getUnidades_comida();
                    if (comida_comedor>0){
                        condicion_comedor.signalAll();
                    }
                    Random aleatorio = new Random();
                    int num = aleatorio.nextInt(1000) + 1000;
                    sleep(num);
                    System.out.println("------------------------------------"+ obrera.getId_hormiga() +obrera.getIteracion());
                    System.out.println("SOY UN HORMIGA PAR DE ID " + id + "ITERACION: " + obrera.getIteracion());
                    llevando_comida.remove(obrera);
                    mostrar_llevarComida(llevando_comida);
                    System.out.println("************************************");
                    String com = String.valueOf(comida_comedor);
                    h_8.setText(com);
                    logger.log("Unidades de comida en el comedor(obrera par): " + comida_comedor);
                    obrera.setUnidades_comida(0);
                    
                }
                else{                  //Entran a comer
                    zona_comida.add(obrera);
                    mostrar_zonaComida(zona_comida);
                    /*if (comida_almacen<=0){
                        sleep(1000);
                    }*/
                    if (comida_comedor<=0) {
                        condicion_comedor.await();
                    }
                    comida_comedor--;
                  
                    obrera.setIteracion(0);
                    String com = String.valueOf(comida_comedor);
                    h_8.setText(com);
                    logger.log("Hormiga obrera con ID: " + obrera.getId_hormiga()+ " ha comido una unidad");
                    logger.log("Unidades disponible de comida en el COMEDOR(obrera): " + comida_comedor);
                    //System.out.println("Unidades disponibles de comida en el comedor: " + comida_comedor);
                    //sleep(3000);
                    zona_comida.remove(obrera);
                    mostrar_zonaComida(zona_comida);
                    
                    }
                } 
            else if (o instanceof Hormiga_Soldado) {
                Hormiga_Soldado soldado = (Hormiga_Soldado) o;
                zona_comida.add(soldado);
                mostrar_zonaComida(zona_comida);
                logger.log("Hormiga soldado con ID: " + soldado.getId_hormiga() + "esta en el COMEDOR");
                sleep(3000);


                if (comida_comedor<=0) {
                        condicion_comedor.await();
                    }
                comida_comedor--;

                String com = String.valueOf(comida_comedor);
                h_8.setText(com);
                logger.log("Unidades disponible de comida en el COMEDOR(soldado): " + comida_comedor);
                zona_comida.remove(soldado);
                mostrar_zonaComida(zona_comida);
                
            } else if (o instanceof Hormiga_Cria) {
                Hormiga_Cria cria = (Hormiga_Cria) o;
                Amenaza am=cria.getA();
                am.comprobarHormigasCria(cria);
                zona_comida.add(cria);
                mostrar_zonaComida(zona_comida);
                logger.log("Hormiga cria con ID: " + cria.getId_hormiga() + "esta en el COMEDOR");
                    Random aleatorio = new Random();
                    int num = aleatorio.nextInt(800) + 700;
                    sleep(num);

                    if (comida_comedor<=0) {
                        condicion_comedor.await();
                    }
                    comida_comedor--;

                    String com = String.valueOf(comida_comedor);
                    h_8.setText(com);
                    logger.log("Unidades disponible de comida en el COMEDOR(cria): " + comida_comedor);
                    zona_comida.remove(cria);
                    mostrar_zonaComida(zona_comida);
                    logger.log("Hormiga cria con ID: " + cria.getId_hormiga() + "yendo a zona de DESCANSO");
            } else {
                // El objeto "o" no es del tipo esperado
                throw new IllegalArgumentException("Objeto no vÃ¡lido");
            }
        } finally {
            lock.unlock();
        }
    } 
    public synchronized void mostrar_refugio(ArrayList<Hormiga_Cria> hc){
        ArrayList<String> ids = new ArrayList();
        for (int i=0; i<refugio.size();i++){
           ids.add(refugio.get(i).getId_hormiga());
        }
        h_7.setText(ids.toString());
    }
    
    public  void refugio(Hormiga_Cria c) throws InterruptedException {
        p.comprobar();
        refugio.add(c);
        mostrar_refugio(refugio);
        sleep(30000);
        refugio.remove(c);
        mostrar_refugio(refugio);
    }

    public synchronized void mostrar_descansando (ArrayList<Object> arr){
        ArrayList<String> ids = new ArrayList();
            for (int i=0; i<arr.size();i++){
                if(arr.get(i) instanceof Hormiga_Obrera){
                    Hormiga_Obrera obrera = (Hormiga_Obrera) arr.get(i);
                    String id_obrera=obrera.getId_hormiga();
                    ids.add(id_obrera);
                }
                else if(arr.get(i) instanceof Hormiga_Soldado){
                    Hormiga_Soldado soldado = (Hormiga_Soldado) arr.get(i);
                    String id_soldado=soldado.getId_hormiga();
                    ids.add(id_soldado);
                }
                else if(arr.get(i) instanceof Hormiga_Cria){
                    Hormiga_Cria cria = (Hormiga_Cria) arr.get(i);
                    String id_cria= cria.getId_hormiga();
                    ids.add(id_cria);
                }
            }
            h_5.setText(ids.toString());
    }
    public  void descanso(Object o) throws InterruptedException{
            p.comprobar();
            zona_descanso.add(o);
            mostrar_descansando(zona_descanso);
            if(o instanceof Hormiga_Obrera){
                Hormiga_Obrera obrera = (Hormiga_Obrera) o;
                System.out.println("hormiga obrera en la zona de descanso");
                logger.log("Hormiga obrera con ID: " + obrera.getId_hormiga() + "esta DESCANSANDO");
                sleep(1000);
                zona_descanso.remove(o);
                mostrar_descansando(zona_descanso);
            }
            else if (o instanceof Hormiga_Soldado){
                Hormiga_Soldado soldado = (Hormiga_Soldado) o;
                logger.log("Hormiga soldado con ID: " + soldado.getId_hormiga() + "esta DESCANSANDO");
                sleep (2000);
                zona_descanso.remove(o);
                mostrar_descansando(zona_descanso);
                int it = soldado.getIteracion() + 1;
                soldado.setIteracion(it);
                if (soldado.getIteracion() == 6){
                    comedor(soldado);
                }
            }else if (o instanceof Hormiga_Cria){
                Hormiga_Cria cria = (Hormiga_Cria) o;
                Amenaza am=cria.getA();
                am.comprobarHormigasCria(cria);
                sleep (4000);
                logger.log("Hormiga cria con ID: " + cria.getId_hormiga() + "esta DESCANSANDO");
                zona_descanso.remove(cria);
                mostrar_descansando(zona_descanso);
            }else {
                // El objeto "o" no es del tipo esperado
                throw new IllegalArgumentException("Objeto no vÃ¡lido");
            }
            mostrar_descansando(zona_descanso);
        }
    public synchronized void mostrar_instruccion(ArrayList<Hormiga_Soldado> arr){
        ArrayList<String> ids = new ArrayList();
        for (int i=0; i<arr.size();i++){
            ids.add(arr.get(i).getId_hormiga());
        }
        h_4.setText(ids.toString());
    }
    public  void instruccion(Hormiga_Soldado s) throws InterruptedException{
        p.comprobar();
        zona_instruccion.add(s);
        mostrar_instruccion(zona_instruccion);
        logger.log("Hormiga soldado con ID: " + s.getId_hormiga()+ "esta ejerciendo la INSTRUCCION");
        Random aleatorio = new Random();
        int num = aleatorio.nextInt(800) + 700;
        sleep(num);
        zona_instruccion.remove(s);
        mostrar_instruccion(zona_instruccion);
        descanso(s);
    }
    
    public  void entrarColonia(Object o) throws InterruptedException {
        semaforoEntrada.acquire();
        try {
            p.comprobar();
            Thread.sleep(100);
            fuera.remove(o);
            // Convertir el objeto "o" al tipo de clase adecuado
            if (o instanceof Hormiga_Obrera) {
                Hormiga_Obrera obrera = (Hormiga_Obrera) o;
                // Acceder al atributo "id" y tipo de hormiga
                String id = obrera.getId_hormiga();
                int com = obrera.getUnidades_comida();
                String tipo = "obrera";
                // Imprimir el tipo de hormiga y su ID
                //(System.out.println("Hormiga " + tipo + " " + id + " HA ENTRADO A LA COLONIA  CON "+ com +"unidades de comida");
                logger.log("Hormiga " + tipo + " " + id + " HA ENTRADO A LA COLONIA  CON "+ com +"unidades de comida");
            } else if (o instanceof Hormiga_Soldado) {
                Hormiga_Soldado soldado = (Hormiga_Soldado) o;
                // Acceder al atributo "id" y tipo de hormiga
                String id = soldado.getId_hormiga();
                String tipo = "soldado";
                // Imprimir el tipo de hormiga y su ID
                //System.out.println("Hormiga " + tipo + " " + id + " HA ENTRADO A LA COLONIA");
                logger.log("Hormiga " + tipo + " " + id + " HA ENTRADO A LA COLONIA");
            } else if (o instanceof Hormiga_Cria) {
                Hormiga_Cria cria = (Hormiga_Cria) o;
                // Acceder al atributo "id" y tipo de hormiga
                String id = cria.getId_hormiga();
                String tipo = "cria";
                // Imprimir el tipo de hormiga y su ID
                //System.out.println("Hormiga " + tipo + " " + id + " HA ENTRADO A LA COLONIA");
                logger.log("Hormiga " + tipo + " " + id + " HA ENTRADO A LA COLONIA");
            } else {
                // El objeto "o" no es del tipo esperado
                throw new IllegalArgumentException("Objeto no vÃ¡lido");
            }

            hormigas.add(o);
            } finally {
                semaforoEntrada.release();
            }
    }

    /* FUNCION VÃLIDA Y MUCHO MAMS SIMPLE public void entrarColonia (Object o) throws InterruptedException{           
        
        semaforoEntrada.acquire();
        try {
            Thread.sleep(100);
            hormigas.add(o);
            System.out.println("Hormiga  HA ENTRADO A LA COLONIA");
        } finally {
            semaforoEntrada.release();
        }
    } */
    public  void mostrarSalirColonia(ArrayList<Hormiga_Obrera> ob) {
        ArrayList<String> ids = new ArrayList();
        for (int i = 0; i < ob.size(); i++) {
            ids.add(ob.get(i).getId_hormiga());
        }
        h_1.setText(ids.toString());

    }

    public void salirColonia(Hormiga_Obrera h) throws InterruptedException {
        semaforoSalida.acquire();
        try {
            p.comprobar();
            sleep(100);
            hormigas.remove(h);
            fuera.add(h);
            //System.out.println("Sale de la colonia");
            logger.log("Hormiga obrera con ID: " + h.getId_hormiga() + "esta saliendo de la colonia");
            mostrarSalirColonia(fuera);
        } finally {
            semaforoSalida.release();
        }
    }
    
}