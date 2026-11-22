import java.util.ArrayList;

public class pruebas {
    public static void main(String[] args) {
        String[] inventarioInicial = new String[4];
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
    }
}
