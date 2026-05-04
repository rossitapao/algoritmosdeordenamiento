import java.util.Arrays;

public class Insertion {

    public static void sort(int[] original, boolean asc) {

        int[] arr = Arrays.copyOf(original, original.length);

        int comparaciones = 0;
        int cambios = 0;
        int iteraciones = 0;

        System.out.println("Arreglo original:");
        System.out.println(Arrays.toString(arr));

        for (int i = 1; i < arr.length; i++) {

            int key = arr[i];
            int j = i - 1;

            iteraciones++;
            System.out.println("\nI" + iteraciones);

            while (j >= 0) {

                comparaciones++;

                boolean condicion = asc ? arr[j] > key : arr[j] < key;

                System.out.print(Arrays.toString(arr));
                System.out.print("  i=" + i + " j=" + j);
                System.out.print("  a=" + arr[j] + " b=" + key);

                if (condicion) {
                    arr[j + 1] = arr[j];
                    j--;
                    cambios++;
                    System.out.println("  cambio=si");
                } else {
                    System.out.println("  cambio=no");
                    break;
                }
            }

            arr[j + 1] = key;
        }

        System.out.println("\nend = " + Arrays.toString(arr));
        System.out.println("Comparaciones = " + comparaciones);
        System.out.println("Iteraciones = " + iteraciones);
        System.out.println("Cambios = " + cambios);
    }
}