import java.io.*;
import java.nio.file.*;
import java.util.*;

public class ArchivoUtil {
    private final String ruta;

    public ArchivoUtil(String ruta) {
        this.ruta = ruta;
    }

    public List<String> leerLineas() {
        try {
            Path p = Paths.get(ruta);
            if (!Files.exists(p)) return new ArrayList<>();
            return Files.readAllLines(p);
        } catch (IOException e) {
            System.out.println("Error al leer archivo: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    public void escribirLineas(List<String> lineas) {
        try {
            Path p = Paths.get(ruta);
            Files.write(p, lineas, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
        } catch (IOException e) {
            System.out.println("Error al escribir archivo: " + e.getMessage());
        }
    }
}
