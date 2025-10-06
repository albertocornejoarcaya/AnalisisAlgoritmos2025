package g8.analisis_algoritmos.Busqueda;

import java.util.Arrays;

public class BusquedaBinaria {
    // Busca en array ordenado
    public static int binarySearch(int[] arr, int target) {
        int l = 0, r = arr.length - 1;
        while (l <= r) {
            int mid = l + (r - l) / 2;
            if (arr[mid] == target) return mid;
            else if (arr[mid] < target) l = mid + 1;
            else r = mid - 1;
        }
        return -1;
    }

    public static String demo(String numbersCsv, String targetStr) {
        int[] arr = parse(numbersCsv);
        Arrays.sort(arr);
        int t = Integer.parseInt(targetStr.trim());
        int idx = binarySearch(arr, t);
        StringBuilder sb = new StringBuilder();
        sb.append("Array ordenado: ").append(Arrays.toString(arr)).append("\n");
        if (idx >= 0) sb.append("Elemento ").append(t).append(" en índice ").append(idx);
        else sb.append("Elemento ").append(t).append(" no encontrado.");
        return sb.toString();
    }

    private static int[] parse(String csv) {
        String[] parts = csv.split(",");
        int[] arr = new int[parts.length];
        for (int i = 0; i < parts.length; i++) arr[i] = Integer.parseInt(parts[i].trim());
        return arr;
    }
}