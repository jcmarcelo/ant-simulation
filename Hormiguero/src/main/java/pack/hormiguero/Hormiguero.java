package pack.hormiguero;

import java.util.ArrayList;
import java.util.concurrent.ThreadLocalRandom;

public class Hormiguero {
    
    public static void main(String[] args) throws InterruptedException {
        /*ArrayList<Object> hormigas = new ArrayList<>();
        ArrayList<Object> zona_comida = new ArrayList<>();
        ArrayList<Hormiga_Soldado> zona_instruccion = new ArrayList<>();
        ArrayList<Hormiga_Obrera> almacen_comida = new ArrayList<>();
        ArrayList<Hormiga_Cria> refugio = new ArrayList<>();
        ArrayList<Object> zona_descanso = new ArrayList<>();
        Colonia col = new Colonia(hormigas,zona_comida,zona_instruccion,almacen_comida,refugio,zona_descanso,hormigas_Fuera,h_Almacen,h_Zcomida,h_Instruccion,h_Descanso,h_Refugio,unidad_Comida_almacen,unidad_Comida_comedor);
 
        
        
        int contadorObreras = 0;
        int contadorSoldados = 0;
        int contadorCrias = 0;
        

        for (int i = 1; i <= 20; i++) {
            if (i % 3 == 0) {
                
                Hormiga_Obrera obrera = new Hormiga_Obrera("HO" + (contadorObreras + 1), 0, 0, col);
                double tiempoEspera = ThreadLocalRandom.current().nextDouble(0.8, 3.5);
                Thread.sleep((long) (tiempoEspera * 1000));
                obrera.start();
                contadorObreras++;
                
                // Crear una hormiga soldado
                Hormiga_Soldado soldado = new Hormiga_Soldado("HS" + (contadorSoldados + 1), 0, col);
                double tiempoEsperaSoldado = ThreadLocalRandom.current().nextDouble(0.8, 3.5);
                Thread.sleep((long) (tiempoEsperaSoldado * 1000));
                soldado.start();
                contadorSoldados++;

                // Crear una hormiga cría
                Hormiga_Cria cria = new Hormiga_Cria("HC" + (contadorCrias + 1), 0, false, col);
                double tiempoEsperaCria = ThreadLocalRandom.current().nextDouble(0.8, 3.5);
                Thread.sleep((long) (tiempoEsperaCria * 1000));
                cria.start();
                contadorCrias++;
            } else {
                // Crear una hormiga obrera
                Hormiga_Obrera obrera = new Hormiga_Obrera("HO" + (contadorObreras + 1), 0, 0, col);
                double tiempoEsperaObrera = ThreadLocalRandom.current().nextDouble(0.8, 3.5);
                Thread.sleep((long) (tiempoEsperaObrera * 1000));
                obrera.start();
                contadorObreras++;
            }
        }*/

    }
}

