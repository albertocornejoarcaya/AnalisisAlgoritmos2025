package g8.analisis_algoritmos.PD;

public class FloydWarshall {

    public static int[][] solveWithSteps(int[][] dist) {
        int n = dist.length;
        int[][] res = new int[n][n];

        // Copiamos la matriz original
        for (int i = 0; i < n; i++) {
            System.arraycopy(dist[i], 0, res[i], 0, n);
        }

        // Mostrar la original
        FloydWarshallGUI.showMatrix(res, "Matriz Original");

        // Aplicamos Floyd-Warshall paso a paso
        for (int k = 0; k < n; k++) {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    if (res[i][k] + res[k][j] < res[i][j]) {
                        res[i][j] = res[i][k] + res[k][j];
                    }
                }
            }
            // Mostrar matriz después de usar nodo k
            FloydWarshallGUI.showMatrix(res, "Matriz después de considerar N" + k);
        }

        return res;
    }

    // Parsear input tipo: "0,3,INF;2,0,INF;5,INF,0"
    public static int[][] parseInput(String s) {
        String[] rows = s.split(";");
        int n = rows.length;
        int[][] m = new int[n][n];
        for (int i = 0; i < n; i++) {
            String[] parts = rows[i].split(",");
            for (int j = 0; j < n; j++) {
                String val = parts[j].trim();
                if (val.equalsIgnoreCase("INF")) {
                    m[i][j] = 9999;
                } else {
                    m[i][j] = Integer.parseInt(val);
                }
            }
        }
        return m;
    }

    // Formato de impresión en consola / JTextArea
    public static String formatMatrix(int[][] m) {
        StringBuilder sb = new StringBuilder();
        int n = m.length;
        sb.append("\t");
        for (int j = 0; j < n; j++) sb.append("N").append(j).append("\t");
        sb.append("\n");
        for (int i = 0; i < n; i++) {
            sb.append("N").append(i).append("\t");
            for (int j = 0; j < n; j++) {
                sb.append(m[i][j] >= 9999 ? "INF" : m[i][j]).append("\t");
            }
            sb.append("\n");
        }
        return sb.toString();
    }
}