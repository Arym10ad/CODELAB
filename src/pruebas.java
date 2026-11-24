import java.util.ArrayList;
import java.util.Random;

public class pruebas {
    public static void main(String[] args) {
        /*String[] inventarioInicial = new String[4];
        inventarioInicial[0] = "Poción de curación";
        inventarioInicial[1] = "Poción de curación";
        inventarioInicial[2] = "Espada";
        inventarioInicial[3] = "Escudo";

        System.out.println("·· INVENTARIO ··");
        for(int i = 0; i < inventarioInicial.length; i++) {
            System.out.println(inventarioInicial[i]);
        }

        ArrayList<String> inventario = new ArrayList<>();
        for(int i = 0; i < inventarioInicial.length; i++) {
            inventario.add(inventarioInicial[i]);
        }
        for(String item : inventario) {
            System.out.println(item);
        }
        */
        //DECLARO RANDOM
        Random random = new Random();
        //DECLARO ARRAY DE PROBABILIDADES
        int[] probabilidadLoot = new int[3];
        probabilidadLoot[0] = 50;
        probabilidadLoot[1] = 75;
        probabilidadLoot[2] = 100;

        int lootChance = random.nextInt(100) + 1;
        System.out.println(lootChance);

        for(int i = 0; i < probabilidadLoot.length; i++){
            if(probabilidadLoot[i] >= lootChance) {
                System.out.println(probabilidadLoot[i]);
                break;
            }
        }


    }
}
