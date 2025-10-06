package g8.analisis_algoritmos;

import g8.analisis_algoritmos.Backtracking.SaltoCaballo;
import g8.analisis_algoritmos.BusquedaFB.*;
import g8.analisis_algoritmos.Busqueda.BusquedaBinaria;
import g8.analisis_algoritmos.DivConq.MergeSort;
import g8.analisis_algoritmos.Ordenamiento.*;
import g8.analisis_algoritmos.PD.*;
import g8.analisis_algoritmos.Voraz.CambioMoneda;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Analisis_Algoritmos {
    private JFrame frame;
    private JTextArea outputArea;

    public Analisis_Algoritmos() {
        frame = new JFrame("Proyecto Final - Algoritmos (Java)");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(900, 650);

        // Barra de menú
        JMenuBar menuBar = new JMenuBar();

        // Página de inicio
        JMenu inicioMenu = new JMenu("Inicio");
        addMenuItem(inicioMenu, "Integrantes", e -> mostrarIntegrantes());
        menuBar.add(inicioMenu);

        // Menú de Fuerza Bruta
        JMenu fbMenu = new JMenu("Fuerza Bruta");
        addMenuItem(fbMenu, "Búsqueda lineal", e -> runLinearSearch());
        addMenuItem(fbMenu, "Naive Substring Search", e -> runSubstringSearch());
        menuBar.add(fbMenu);

        // Menú de Ordenamiento
        JMenu ordMenu = new JMenu("Ordenamiento");
        addMenuItem(ordMenu, "Bubble Sort", e -> runBubbleSort());
        addMenuItem(ordMenu, "Quick Sort", e -> runQuickSort());
        menuBar.add(ordMenu);

        // Menú de Búsqueda
        JMenu busqMenu = new JMenu("Búsqueda");
        addMenuItem(busqMenu, "Búsqueda Binaria", e -> runBinarySearch());
        menuBar.add(busqMenu);

        // Menú Voraz
        JMenu vorazMenu = new JMenu("Voraz");
        addMenuItem(vorazMenu, "Cambio de Monedas", e -> runCambioMonedas());
        menuBar.add(vorazMenu);

        // Menú Divide y Conquista
        JMenu dycMenu = new JMenu("Divide y Conquista");
        addMenuItem(dycMenu, "Merge Sort", e -> runMergeSort());
        menuBar.add(dycMenu);

        // Menú Backtracking
        JMenu backMenu = new JMenu("Backtracking");
        addMenuItem(backMenu, "Salto del Caballo", e -> runSaltoCaballo());
        menuBar.add(backMenu);

        // Menú Programación Dinámica
        JMenu pdMenu = new JMenu("Programación Dinámica");
        addMenuItem(pdMenu, "Knapsack 0/1", e -> runKnapsack());
        addMenuItem(pdMenu, "Floyd-Warshall", e -> runFloydWarshall());
        menuBar.add(pdMenu);

        // Set MenuBar
        frame.setJMenuBar(menuBar);

        // Área de salida
        outputArea = new JTextArea();
        outputArea.setEditable(false);
        JScrollPane sp = new JScrollPane(outputArea);
        frame.getContentPane().add(sp, BorderLayout.CENTER);

        // Mensaje de bienvenida
        JLabel help = new JLabel("Seleccione un algoritmo desde el menú superior...");
        help.setHorizontalAlignment(SwingConstants.CENTER);
        frame.getContentPane().add(help, BorderLayout.SOUTH);

        frame.setVisible(true);
    }

    private void addMenuItem(JMenu menu, String title, ActionListener al) {
        JMenuItem item = new JMenuItem(title);
        item.addActionListener(al);
        menu.add(item);
    }

    private void mostrarIntegrantes() {
        String integrantes = """
                Integrantes:
                •  Ramos Ynca Álvaro Omar  -  N00397208
                •  Rojas Marín Wilder Enrique  -  N00487018
                •  Carlos Castro Roger Percy  -  N00386640
                •  Cornejo Arcaya Luis Alberto  -  N00255638
                """;
        JOptionPane.showMessageDialog(frame, integrantes, "Integrantes del Proyecto", JOptionPane.INFORMATION_MESSAGE);
    }

    // ---------------- Métodos de ejecución de algoritmos ----------------
    private void runLinearSearch() {
        String arr = JOptionPane.showInputDialog(frame, "Ingrese enteros separados por coma (ej: 5,1,9,3):");
        String t = JOptionPane.showInputDialog(frame, "Ingrese valor a buscar:");
        if (arr == null || t == null) return;
        try {
            String res = BusquedaLineal.demo(arr, t);
            output(res);
        } catch (Exception ex) {
            output("Error en runLinearSearch: " + ex.getMessage());
        }
    }

    private void runSubstringSearch() {
        String text = JOptionPane.showInputDialog(frame, "Ingrese texto (texto donde buscar):");
        String pat = JOptionPane.showInputDialog(frame, "Ingrese patrón a buscar:");
        if (text == null || pat == null) return;
        try {
            String res = BusquedaSubcadena.demo(text, pat);
            output(res);
        } catch (Exception ex) {
            output("Error en runSubstringSearch: " + ex.getMessage());
        }
    }

    private void runBubbleSort() {
        String arr = JOptionPane.showInputDialog(frame, "Ingrese enteros separados por coma:");
        if (arr == null) return;
        try {
            String res = Burbuja.demo(arr);
            output(res);
        } catch (Exception ex) {
            output("Error en runBubbleSort: " + ex.getMessage());
        }
    }

    private void runQuickSort() {
        String arr = JOptionPane.showInputDialog(frame, "Ingrese enteros separados por coma:");
        if (arr == null) return;
        try {
            String res = QuickSort.demo(arr);
            output(res);
        } catch (Exception ex) {
            output("Error en runQuickSort: " + ex.getMessage());
        }
    }

    private void runBinarySearch() {
        String arr = JOptionPane.showInputDialog(frame, "Ingrese enteros separados por coma (serán ordenados automáticamente):");
        String t = JOptionPane.showInputDialog(frame, "Ingrese valor a buscar:");
        if (arr == null || t == null) return;
        try {
            String res = BusquedaBinaria.demo(arr, t);
            output(res);
        } catch (Exception ex) {
            output("Error en runBinarySearch: " + ex.getMessage());
        }
    }

    private void runCambioMonedas() {
        String monedas = JOptionPane.showInputDialog(frame, "Ingrese monedas separadas por coma (ej: 1,5,10,20,50):");
        String monto = JOptionPane.showInputDialog(frame, "Ingrese el monto a descomponer:");
        if (monedas == null || monto == null) return;
        try {
            String res = CambioMoneda.demo(monedas, monto);
            output(res);
        } catch (Exception ex) {
            output("Error en runCambioMonedas: " + ex.getMessage());
        }
    }

    private void runMergeSort() {
        String arr = JOptionPane.showInputDialog(frame, "Ingrese enteros separados por coma:");
        if (arr == null) return;
        try {
            String res = MergeSort.demo(arr);
            output(res);
        } catch (Exception ex) {
            output("Error en runMergeSort: " + ex.getMessage());
        }
    }

    private void runSaltoCaballo() {
        String n = JOptionPane.showInputDialog(frame, "Ingrese tamaño del tablero (ej: 8):");
        if (n == null) return;
        try {
            SaltoCaballo.demo(n);
        } catch (Exception ex) {
            output("Error en runSaltoCaballo: " + ex.getMessage());
        }
    }

    private void runKnapsack() {
        String wStr = JOptionPane.showInputDialog(frame, "Ingrese pesos separados por coma (ej: 1,3,4):");
        String vStr = JOptionPane.showInputDialog(frame, "Ingrese valores separados por coma (ej: 1500,2000,3000):");
        String capStr = JOptionPane.showInputDialog(frame, "Ingrese capacidad máxima (ej: 4):");
        if (wStr == null || vStr == null || capStr == null) return;
        try {
            String res = Mochila.demo(wStr, vStr, capStr);
            output(res);
        } catch (Exception ex) {
            output("Error en runKnapsack: " + ex.getMessage());
        }
    }

    private void runFloydWarshall() {
        String info = JOptionPane.showInputDialog(frame, "Ingrese matriz (ej: 0,3,INF;2,0,INF;5,INF,0):");
        if (info == null) return;
        try {
            int[][] original = FloydWarshall.parseInput(info);
            int[][] result = FloydWarshall.solveWithSteps(original);
            output("Matriz original:\n" + FloydWarshall.formatMatrix(original));
            output("Matriz resultante:\n" + FloydWarshall.formatMatrix(result));
        } catch (Exception ex) {
            output("Error en runFloydWarshall: " + ex.getMessage());
        }
    }

    private void output(String text) {
        outputArea.append(text + "\n\n");
        outputArea.setCaretPosition(outputArea.getDocument().getLength());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Analisis_Algoritmos::new);
    }
}