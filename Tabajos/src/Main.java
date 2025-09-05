import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // -------- LISTA DE NÚMEROS --------
        List<Integer> numeros = Arrays.asList(10, 20, 30, 40, 50, 60);

        int suma = 0;
        for (int n : numeros) {
            suma += n;
        }
        System.out.println("Lista de números: " + numeros);
        System.out.println("Suma de números: " + suma);

        // -------- LISTA DE NOMBRES --------
        List<String> nombres = new ArrayList<>();
        nombres.add("Carlos");
        nombres.add("Ana");
        nombres.add("Luis");
        nombres.add("María");

        System.out.println("\nImpresión con for:");
        for (int i = 0; i < nombres.size(); i++) {
            System.out.println(nombres.get(i));
        }

        System.out.println("\nImpresión con foreach:");
        for (String nombre : nombres) {
            System.out.println(nombre);
        }

        System.out.println("\nImpresión con while:");
        int i = 0;
        while (i < nombres.size()) {
            System.out.println(nombres.get(i));
            i++;
        }
    }
}
