import java.io.*;
import java.util.ArrayList;

public class GestorArchivos {

    // --- LECTURA DE TEXTO ---
    public void leerTexto(String ruta) {
        File archivo = new File(ruta);
        // TRY-CATCH OBLIGATORIO
        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                System.out.println(linea);
            }
        } catch (FileNotFoundException e) {
            System.err.println("Archivo no encontrado: " + e.getMessage());
        } catch (IOException e) {
            System.err.println("Error de E/S: " + e.getMessage());
        }
    }

    // --- ESCRITURA DE TEXTO ---
    public void escribirTexto(String ruta, String contenido) {
        // El 'true' en FileWriter es para append (agregar al final), false para sobrescribir
        try (PrintWriter pw = new PrintWriter(new FileWriter(ruta, true))) {
            pw.println(contenido);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // --- SERIALIZACIÓN (Guardar objetos enteros) ---
    // IMPORTANTE: La clase del objeto debe implementar 'Serializable'
    public void guardarObjeto(String ruta, Object obj) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ruta))) {
            oos.writeObject(obj);
        } catch (IOException e) { e.printStackTrace(); }
    }

    public Object leerObjeto(String ruta) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ruta))) {
            return ois.readObject();
        } catch (Exception e) { return null; }
    }

    // --- EXCEPCIÓN PERSONALIZADA ---
    public void validarEdad(int edad) throws MiExcepcion {
        if (edad < 18) throw new MiExcepcion("Es menor de edad");
    }
}

// Poné esto en otro archivo o abajo de todo
class MiExcepcion extends Exception {
    public MiExcepcion(String msg) { super(msg); }
}
