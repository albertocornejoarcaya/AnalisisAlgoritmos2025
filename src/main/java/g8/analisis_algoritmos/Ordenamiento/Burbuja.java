package g8.analisis_algoritmos.Ordenamiento;



import java.util.Arrays;

public class Burbuja {
    public static void bubbleSort(int[] a) {
        int n = a.length;
        boolean swapped;
        for (int i = 0; i < n - 1; i++) {
            swapped = false;
            for (int j = 0; j < n - 1 - i; j++) {
                if (a[j] > a[j + 1]) {
                    int tmp = a[j];
                    a[j] = a[j + 1];
                    a[j + 1] = tmp;
                    swapped = true;
                }
            }
            if (!swapped) break;
        }
    }

    public static String demo(String csv) {
        
        int[] arr = parse(csv);
        bubbleSort(arr);
        return 
                "Arreglo orginal: " +csv +
                "\nResultado BubbleSort: " + Arrays.toString(arr);
    }

    private static int[] parse(String csv) {
        String[] p = csv.split(",");
        int[] arr = new int[p.length];
        for (int i = 0; i < p.length; i++) arr[i] = Integer.parseInt(p[i].trim());
        return arr;
    }
}
