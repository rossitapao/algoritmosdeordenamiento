import java.util.Arrays;

public class Shell {

    public static void sort(int[] original, boolean asc) {

        int[] arr = Arrays.copyOf(original, original.length);

        int comparaciones = 0;
        int cambios = 0;
        int iteraciones = 0;

        System.out.println("Arreglo original:");
        System.out.println(Arrays.toString(arr));

        for (int gap = arr.length / 2; gap > 0; gap /= 2) {

            System.out.println("\nGAP = " + gap);

            for (int i = gap; i < arr.length; i++) {

                int temp = arr[i];
                int j = i;

                iteraciones++;
                System.out.println("\nI" + iteraciones);

                while (j >= gap) {

                    comparaciones++;

                    boolean condicion = asc ? arr[j - gap] > temp : arr[j - gap] < temp;

                    System.out.print(Arrays.toString(arr));
                    System.out.print("  gap=" + gap);
                    System.out.print("  i=" + i + " j=" + j);
                    System.out.print("  a=" + arr[j - gap] + " b=" + temp);

                    if (condicion) {
                        arr[j] = arr[j - gap];
                        j -= gap;
                        cambios++;
                        System.out.println("  cambio=si");
                    } else {
                        System.out.println("  cambio=no");
                        break;
                    }
                }

                arr[j] = temp;
            }
        }

        System.out.println("\nend = " + Arrays.toString(arr));
        System.out.println("Comparaciones = " + comparaciones);
        System.out.println("Iteraciones = " + iteraciones);
        System.out.println("Cambios = " + cambios);
    }
}