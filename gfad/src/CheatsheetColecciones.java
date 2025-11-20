import java.util.*;

public class CheatsheetColecciones {
    public static void main(String[] args) {
        // --- 1. LISTAS (Permiten duplicados, orden de inserción) ---
        List<String> lista = new ArrayList<>();
        lista.add("Dato 1");
        lista.add("Dato 2");
        // Ordenar
        Collections.sort(lista);
        // Iterar
        for (String s : lista) { System.out.println(s); }

        // --- 2. SETS (No duplicados, sin orden garantizado - HashSet) ---
        Set<Integer> conjunto = new HashSet<>();
        conjunto.add(1);
        conjunto.add(1); // No se agrega

        // --- 3. MAPS (Clave - Valor) ---
        Map<String, Integer> diccionario = new HashMap<>();
        diccionario.put("Juan", 10);
        diccionario.put("Ana", 9);

        // Recorrer Map
        for (Map.Entry<String, Integer> entry : diccionario.entrySet()) {
            System.out.println("K: " + entry.getKey() + " V: " + entry.getValue());
        }

        // --- 4. COLA (Queue) - FIFO ---
        Queue<String> cola = new LinkedList<>();
        cola.offer("Primero");
        String atendido = cola.poll(); // Saca y devuelve

        // --- 5. PILA (Stack) - LIFO ---
        Stack<String> pila = new Stack<>();
        pila.push("Base");
        pila.pop(); // Saca el último
    }
}
