import java.util.ArrayList;
import java.util.Scanner;
import java.util.Random;

public class CODELAB {
    public static void main(String[] args) {
        //DECLARO DATOS HEROE
        int vidaHeroe = 100;
        int potion = 2;
        final int DAÑO_ESPADA = 25;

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
        while(vidaHeroe > 0) {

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
                                potion++;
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

            //COMPROBACION DE HP + USO DE POCIONES PARA LA CURA
            System.out.println("Vida: " + vidaHeroe);
            System.out.println("Pociones: " + potion);

            if(vidaHeroe >= 1 && vidaHeroe <= 19) {
                System.out.println("¡Vida critica!");
                if(potion > 0) {
                    potion--;
                    vidaHeroe = 50;
                    System.out.println("Has usado una pocion!");
                    System.out.println("vida: " + vidaHeroe);
                    System.out.println("Pociones: " + potion);
                } else {
                    System.out.println("No te quedan Pociones");
                }
            } else if(vidaHeroe <= 0) {
                System.out.println("has sido derrotado...");
                System.out.println("GAME OVER");
            }
        }
        System.out.println("ENEMIGOS SUPERADOS: " + enemigosSuperados);
        scan.close();
    }
}