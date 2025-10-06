package g8.analisis_algoritmos.BusquedaFB;

public class BusquedaLineal {
    
    // Busca un valor en el arreglo, retorna índice o -1 si no lo encuentra
    public static int BusquedaLineal(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) return i;
        }
        return -1;
    }

    // Método de demostración
    public static String demo(String numbersCsv, String targetStr) {
        int[] arr = parse(numbersCsv);
        int target = Integer.parseInt(targetStr.trim());
        
        int idx = BusquedaLineal(arr, target);
        
        if (idx >= 0) 
            return "Array: " + java.util.Arrays.toString(arr) + 
                   "\nElemento " + target + " encontrado en índice " + idx;
        else 
            return "Array: " + java.util.Arrays.toString(arr) + 
                   "\nElemento " + target + " no encontrado.";
    }

    // Convierte una cadena CSV en arreglo de enteros
    private static int[] parse(String csv) {
        String[] parts = csv.split(",");
        int[] arr = new int[parts.length];
        for (int i = 0; i < parts.length; i++) {
            arr[i] = Integer.parseInt(parts[i].trim());
        }
        return arr;
    }
}
