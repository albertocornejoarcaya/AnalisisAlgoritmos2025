package g8.analisis_algoritmos.BusquedaFB;

public class BusquedaSubcadena {
    
    // Método que implementa la búsqueda de subcadenas
    // Recibe un texto y un patrón, devuelve el índice inicial de la primera coincidencia o -1 si no existe
    public static int naiveSearch(String text, String pat) {
        int n = text.length(), m = pat.length();  // n = longitud del texto, m = longitud del patrón
        
        // Recorre el texto desde 0 hasta (n - m), porque más allá ya no cabe el patrón
        for (int i = 0; i + m <= n; i++) {
            int j;
            
            // Compara carácter por carácter entre el patrón y la subcadena del texto que empieza en i
            for (j = 0; j < m; j++) {
                // Si en algún momento los caracteres no coinciden, se rompe el ciclo
                if (text.charAt(i + j) != pat.charAt(j)) break;
            }
            
            // Si j llegó hasta m, significa que todos los caracteres coincidieron
            if (j == m) return i;  // Se devuelve el índice i donde empieza el patrón
        }
        
        // Si se recorrió todo el texto y no hubo coincidencia, devuelve -1
        return -1;
    }

    // Método de demostración: prepara un mensaje explicando el resultado
    public static String demo(String text, String pat) {
        int idx = naiveSearch(text, pat);  // Ejecuta la búsqueda
        
        // Si el patrón se encontró en alguna posición
        if (idx >= 0) {
            return 
                "Texto ingresado: " +  text +        // Muestra el texto completo
                "\nPatrón buscado: " + pat +        // Muestra el patrón
                "\nPatrón encontrado en índice " + idx; // Indica la posición donde empieza el patrón
        }
        // Si no se encontró el patrón
        else return "Patrón no encontrado.";
    }
}

