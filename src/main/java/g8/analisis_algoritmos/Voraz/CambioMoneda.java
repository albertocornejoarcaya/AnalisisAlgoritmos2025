 package g8.analisis_algoritmos.Voraz;
import g8.analisis_algoritmos.DivConq.MergeSort;
import java.util.*;

public class CambioMoneda {
    // Devuelve el desglose de monedas para un monto dado
    public static String cambio(int[] monedas, int monto) {
        MergeSort.demo(monedas); // Ordenamos las monedas
        StringBuilder sb = new StringBuilder();

        sb.append("Monto: ").append(monto).append("\n");

        // Mostrar denominaciones ingresadas (ordenadas)
        sb.append("Denominaciones disponibles: ")
          .append(Arrays.toString(monedas)).append("\n");

        List<Integer> usadas = new ArrayList<>();
        int restante = monto;

        // Empezamos desde la moneda más grande hacia abajo (Greedy)
        for (int i = monedas.length - 1; i >= 0; i--) {
            while (restante >= monedas[i]) {
                restante -= monedas[i];
                usadas.add(monedas[i]);
            }
        }

        // Resultados
        sb.append("Monedas usadas: ").append(usadas).append("\n");
        sb.append("Cantidad de monedas: ").append(usadas.size());

        return sb.toString();
    }

    // Método de demostración
    public static String demo(String monedasCsv, String montoStr) {
        String[] parts = monedasCsv.split(",");
        int[] monedas = new int[parts.length];
        for (int i = 0; i < parts.length; i++) {
            monedas[i] = Integer.parseInt(parts[i].trim());
        }
        int monto = Integer.parseInt(montoStr.trim());
        return cambio(monedas, monto);
    }
}