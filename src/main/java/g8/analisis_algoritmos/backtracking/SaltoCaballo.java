package g8.analisis_algoritmos.Backtracking;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SaltoCaballo extends JPanel {
    private static int N = 8;
    private static int[][] sol;
    private static final int[] movX = {2, 1, -1, -2, -2, -1, 1, 2};
    private static final int[] movY = {1, 2, 2, 1, -1, -2, -2, -1};

    // Lista de pasos (pares de coordenadas)
    private static List<Point> recorrido = new ArrayList<>();
    private int pasoActual = 0;

    public SaltoCaballo(int n) {
        N = n;
        sol = new int[N][N];
        for (int[] fila : sol) Arrays.fill(fila, -1);
        sol[0][0] = 0;
    }

    // Verifica si es seguro moverse
    private static boolean esSeguro(int x, int y) {
        return (x >= 0 && y >= 0 && x < N && y < N && sol[x][y] == -1);
    }

    // Backtracking para resolver y almacenar recorrido
    private static boolean resolver(int x, int y, int paso) {
        recorrido.add(new Point(x, y));
        if (paso == N * N) return true;

        for (int i = 0; i < 8; i++) {
            int nx = x + movX[i];
            int ny = y + movY[i];
            if (esSeguro(nx, ny)) {
                sol[nx][ny] = paso;
                if (resolver(nx, ny, paso + 1)) return true;
                sol[nx][ny] = -1; // backtrack
                recorrido.remove(recorrido.size() - 1);
            }
        }
        return false;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        int size = Math.min(getWidth(), getHeight()) / N;

        // Dibujar tablero estilo ajedrez
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                if ((i + j) % 2 == 0) g.setColor(Color.WHITE);
                else g.setColor(Color.LIGHT_GRAY);
                g.fillRect(j * size, i * size, size, size);
            }
        }

        // Dibujar recorrido hasta pasoActual
        g.setFont(new Font("Arial", Font.BOLD, size / 3));
        for (int k = 0; k <= pasoActual && k < recorrido.size(); k++) {
            Point p = recorrido.get(k);
            int x = p.y * size;
            int y = p.x * size;

            if (k == pasoActual) {
                g.setColor(Color.RED); // caballo actual
                g.fillOval(x + size / 4, y + size / 4, size / 2, size / 2);
            }

            g.setColor(Color.BLACK);
            g.drawString(String.valueOf(k), x + size / 3, y + size / 2);
        }
    }

    // Animación paso a paso
    public void animar() {
        new Thread(() -> {
            for (pasoActual = 0; pasoActual < recorrido.size(); pasoActual++) {
                repaint();
                try {
                    Thread.sleep(400);
                } catch (InterruptedException ignored) {}
            }
        }).start();
    }

    public static void demo(String nStr) {
        try {
            N = Integer.parseInt(nStr.trim());
        } catch (Exception e) {
            N = 8;
        }

        sol = new int[N][N];
        for (int[] fila : sol) Arrays.fill(fila, -1);
        sol[0][0] = 0;
        recorrido.clear();

        if (!resolver(0, 0, 1)) {
            JOptionPane.showMessageDialog(null, "No hay solución para tablero " + N + "x" + N);
            return;
        }

        JFrame f = new JFrame("Salto del Caballo - Backtracking");
        SaltoCaballo panel = new SaltoCaballo(N);
        f.add(panel);
        f.setSize(600, 600);
        f.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        f.setVisible(true);

        panel.animar();
    }
}
