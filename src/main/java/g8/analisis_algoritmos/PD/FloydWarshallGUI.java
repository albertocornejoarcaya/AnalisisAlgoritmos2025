

package g8.analisis_algoritmos.PD;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class FloydWarshallGUI {
    public static void showMatrix(int[][] matrix, String title) {
        int n = matrix.length;
        String[] columnNames = new String[n + 1];
        columnNames[0] = "";
        for (int i = 0; i < n; i++) columnNames[i + 1] = "N" + i;

        Object[][] data = new Object[n][n + 1];
        for (int i = 0; i < n; i++) {
            data[i][0] = "N" + i;
            for (int j = 0; j < n; j++) {
                data[i][j + 1] = (matrix[i][j] >= 9999 ? "INF" : matrix[i][j]);
            }
        }

        JTable table = new JTable(new DefaultTableModel(data, columnNames));
        table.setEnabled(false);
        table.setRowHeight(30);

        JFrame frame = new JFrame(title);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.add(new JScrollPane(table), BorderLayout.CENTER);
        frame.setSize(450, 300);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}