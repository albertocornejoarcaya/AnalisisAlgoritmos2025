package g8.analisis_algoritmos.DivConq;

import java.util.Arrays;

public class MergeSort {
    public static void mergeSort(int[] a, int l, int r) {
        if (l >= r) return;
        int m = (l + r) / 2;
        mergeSort(a, l, m);
        mergeSort(a, m + 1, r);
        merge(a, l, m, r);
    }

    private static void merge(int[] a, int l, int m, int r) {
        int n1 = m - l + 1, n2 = r - m;
        int[] L = new int[n1], R = new int[n2];
        for (int i = 0; i < n1; i++) L[i] = a[l + i];
        for (int j = 0; j < n2; j++) R[j] = a[m + 1 + j];
        int i = 0, j = 0, k = l;
        while (i < n1 && j < n2) {
            if (L[i] <= R[j]) a[k++] = L[i++];
            else a[k++] = R[j++];
        }
        while (i < n1) a[k++] = L[i++];
        while (j < n2) a[k++] = R[j++];
    }

    public static String demo(String csv) {
        int[] arr = parse(csv);
        mergeSort(arr, 0, arr.length - 1);
        return "Resultado MergeSort (Divide & Conquista): " + Arrays.toString(arr);
    }
    public static int[] demo(int[] arr) {

        mergeSort(arr, 0, arr.length - 1);
        return arr;
    }


    private static int[] parse(String csv) {
        String[] p = csv.split(",");
        int[] arr = new int[p.length];
        for (int i = 0; i < p.length; i++) arr[i] = Integer.parseInt(p[i].trim());
        return arr;
    }
}
