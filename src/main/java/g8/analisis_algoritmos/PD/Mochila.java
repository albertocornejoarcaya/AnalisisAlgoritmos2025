package g8.analisis_algoritmos.PD;
import java.util.*;

public class Mochila {
    public static String demo(String wStr, String vStr, String capStr) {
        // Convertir pesos
        String[] wParts = wStr.split(",");
        int[] weights = new int[wParts.length];
        for (int i = 0; i < wParts.length; i++) {
            weights[i] = Integer.parseInt(wParts[i].trim());
        }

        // Convertir valores
        String[] vParts = vStr.split(",");
        int[] values = new int[vParts.length];
        for (int i = 0; i < vParts.length; i++) {
            values[i] = Integer.parseInt(vParts[i].trim());
        }

        // Capacidad
        int capacity = Integer.parseInt(capStr.trim());

        // Ejecutar knapsack
        return solveKnapsack(weights, values, capacity);
    }

    private static String solveKnapsack(int[] w, int[] v, int cap) {
        int n = w.length;
        int[][] dp = new int[n + 1][cap + 1];

        // Programación dinámica
        for (int i = 1; i <= n; i++) {
            for (int j = 0; j <= cap; j++) {
                if (w[i - 1] <= j) {
                    dp[i][j] = Math.max(v[i - 1] + dp[i - 1][j - w[i - 1]], dp[i - 1][j]);
                } else {
                    dp[i][j] = dp[i - 1][j];
                }
            }
        }

        // Reconstruir solución
        int res = dp[n][cap];
        int j = cap;
        List<Integer> items = new ArrayList<>();
        for (int i = n; i > 0 && res > 0; i--) {
            if (res != dp[i - 1][j]) {
                items.add(i); // guardamos el índice (1-based)
                res -= v[i - 1];
                j -= w[i - 1];
            }
        }
        Collections.reverse(items);

        // Construir salida
        StringBuilder sb = new StringBuilder();
        sb.append("Problema de la Mochila 0/1\n");
        sb.append("Pesos ingresados: ").append(Arrays.toString(w)).append("\n");
        sb.append("Valores ingresados: ").append(Arrays.toString(v)).append("\n");
        sb.append("Capacidad de la mochila: ").append(cap).append("\n\n");
        sb.append("➡️ Valor máximo obtenido: ").append(dp[n][cap]).append("\n");
        sb.append("➡️ Objetos seleccionados (índices 1-based): ").append(items).append("\n");

        return sb.toString();
    }
}