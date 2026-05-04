import java.util.Scanner;
import java.util.Arrays;

public class App {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] arreglo = {12, -7, 25, 0, -15, 33, 19, -22, 5, 48, -3};

        int opcion;

        do {
            System.out.println("\n---Algoritmos de Ordenamiento: Inserción y Shell---");
            System.out.println("1. Ejecutar");
            System.out.println("2. Salir");
            System.out.print("Escoge una opción: ");
            opcion = sc.nextInt();

            if (opcion == 1) {

                System.out.print("¿Inserción ascendente? (true/false): ");
                boolean insAsc = sc.nextBoolean();

                System.out.print("¿Shell ascendente? (true/false): ");
                boolean shellAsc = sc.nextBoolean();

                System.out.println("\nArreglo original: " + Arrays.toString(arreglo));

                System.out.println("\n Metodo Insertion: ");
                Insertion.sort(arreglo, insAsc);

                System.out.println("\n Metodo Shell: ");
                Shell.sort(arreglo, shellAsc);
            }

        } while (opcion != 2);

        sc.close();
    }
}