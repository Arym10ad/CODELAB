import java.util.ArrayList;
import java.util.Scanner;
import java.util.Random;

public class CODELAB {
    public static void main(String[] args) {
        //DECLARO DATOS HEROE
        int vidaHeroe = 100;
        int curacionPocion = 50;
        final int DAÑO_ESPADA = 25;
        boolean seHaRetirado = false;

        //DECLARO INVENTARIO INICIAL DEL HÉROE
        //String[] inventarioInicial = {"Poción de curación", "Poción de curación", "Espada", "escudo"};
        String[] inventarioInicial = new String[4];
        inventarioInicial[0] = "Poción de curación";
        inventarioInicial[1] = "Poción de curación";
        inventarioInicial[2] = "Espada";
        inventarioInicial[3] = "Escudo";

        //DECLARO INVENTARIO DEL HÉROE
        ArrayList<String> inventario = new ArrayList<>();
        for(int i = 0; i < inventarioInicial.length; i++) {
            inventario.add(inventarioInicial[i]);
        }

        //DECLARO EL LOOT DE LOS ENEMIGOS
        String[] loot = new String[3];
        loot[0] = "Poción de curación";
        loot[1] = "Anillo de defensa";
        loot[2] = "Anillo de ataque";

        //DECLARO RANDOM
        Random random = new Random();
        //DECLARO ARRAY DE PROBABILIDADES
        int[] probabilidadLoot = new int[3];
        probabilidadLoot[0] = 50;
        probabilidadLoot[1] = 75;
        probabilidadLoot[2] = 100;


        //VALORES DE LOS ENEMIGOS
        //====TRASGO====
        final int VIDA_TRASGO = 50;
        final int DANIO_TRASGO = 20;
        //====TROLL====
        final int VIDA_TROLL = 80;
        final int DANIO_TROLL = 30;

        //PIDO NOMBRE POR TECLADO
        Scanner scan = new Scanner(System.in);
        System.out.println("Cómo se llama tu héroe");
        String nombreHeroe = scan.nextLine();

        //IMPRIMO DATOS PJ
        System.out.println("¡Bienvenido, " + nombreHeroe + "!");
        System.out.println("Vida: " + vidaHeroe);

        //IMPRIMO INVENTARIO DEL HÉROE
        System.out.println("·· INVENTARIO ··");

        //FOR EACH
        //for(String Item : inventarioInicial) {
        //  system.out.println(item);

        //FOR TRADICIONAL
        for(int i = 0; i < inventarioInicial.length; i++) {
            System.out.println(inventarioInicial[i]);
        }


        //CONTADOR ENEMIGOS SUPERADOS
        int enemigosSuperados = 0;

        //INICIALIZO EL BUCLE
        while(vidaHeroe > 0 && !seHaRetirado) {

            //AÑADO DIVERSOS TIPOS DE ENEMIGO + CALCULO DEL DAÑO
            int tipoEnemigo = random.nextInt(2) + 1;
            int golpeEnemigo = 0;
            int vidaEnemigo = 0;
            String nombreEnemigo = "";

            switch(tipoEnemigo) {
                case 1:
                    System.out.println("Aparece un Trasgo...");
                    System.out.println("=== TRASGO ===");
                    nombreEnemigo = "TRASGO";
                    vidaEnemigo = VIDA_TRASGO;
                    golpeEnemigo = DANIO_TRASGO;
                    break;
                case 2:
                    System.out.println("Aparece un troll...");
                    System.out.println("=== TROLL ===");
                    nombreEnemigo = "TROLL";
                    vidaEnemigo = VIDA_TROLL;
                    golpeEnemigo = DANIO_TROLL;
                    break;
            }

            //INICIO DEL BUCLE DE COMBATE

            while(vidaHeroe > 0 && vidaEnemigo > 0) {
                System.out.println(nombreHeroe + " ataca con su espada!");
                System.out.println("Daño de espada = " + DAÑO_ESPADA);
                vidaEnemigo = Math.max(0, (vidaEnemigo - DAÑO_ESPADA));
                System.out.println("Vida enemigo = " + vidaEnemigo);
                if(vidaEnemigo > 0) {
                    System.out.println("El " + nombreEnemigo + " contraataca!");
                    vidaHeroe = Math.max(0, (vidaHeroe - golpeEnemigo));
                    System.out.println(nombreHeroe + " se queda con " + vidaHeroe + " puntos de vida.");
                } else {
                    System.out.println("El " + nombreEnemigo + " ha sido derrotado");
                    enemigosSuperados++;
                    //DECLARO SELECCIÓN DE LOOT AL AZAR
                    int lootChance = random.nextInt(100) + 1;
                    for(int i = 0; i < probabilidadLoot.length; i++) {
                        if(probabilidadLoot[i] >= lootChance) {
                            inventario.add(loot[i]);
                            if(loot[i].equals("Poción de curación")){
                            }
                            System.out.println(loot[i]);
                            System.out.println("===INVENTARIO===");
                            for(String item : inventario){
                                System.out.println(item);
                            }
                            break;
                        }
                    }
                }
            }
            if(vidaHeroe <= 0) {
                System.out.println("has sido derrotado...");
                System.out.println("GAME OVER");
                System.out.println("ENEMIGOS SUPERADOS: " + enemigosSuperados);
            } else {
                //DECLARO MENÚ OPCIONES FINAL DE BATALLA
                System.out.println("=== OPCIONES DISPONIBLES ===");
                System.out.println("1) RETIRARSE DE LA AVENTURA");
                System.out.println("2) CONTINUAR SIN USAR POCIÓN");
                System.out.println("3) USAR POCIÓN DE CURACIÓN Y SEGUIR");
                int option = scan.nextInt();
                switch(option) {
                    case 1:
                        System.out.println("Has decidido terminar tu aventura!");
                        System.out.println("Enemigos derrotados: " + enemigosSuperados);
                        seHaRetirado = true;
                        break;
                    case 2:
                        System.out.println("Has decidido continuar sin usar Poción de curación");
                        break;
                    case 3:
                        if(inventario.contains("Poción de curación")) {
                            inventario.remove("Poción de curación");
                            vidaHeroe = Math.min(100, vidaHeroe + curacionPocion);
                            System.out.println("Has usado - Poción de curación - para restaurar vida!");
                            System.out.println("VIDA: " + vidaHeroe);
                        } else {
                            System.out.println("No te quedan Pociones de curación disponibles...");
                        }
                        break;
                }
            }
        }
        scan.close();
    }
}