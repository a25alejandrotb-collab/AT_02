package Ejercicio1;

import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;

public class FiltrarNombre implements FilenameFilter {

    private String extension;

    public FiltrarNombre(String extension) {
        this.extension = extension;
    }

    @Override
    public boolean accept(File dir, String name) {
        return name.endsWith(extension);
    }

    public static void filtrar(String ruta, String extension) {

        File directorio = new File(ruta);

        if (!directorio.exists() || !directorio.isDirectory()) {
            System.out.println("La ruta no es válida.");
            return;
        }

        FiltrarNombre filtro = new FiltrarNombre(extension);
        try {
            Stream<Path> stream = Files.list(directorio.toPath());

            for (Path path : (Iterable<Path>) stream::iterator) {
                File archivo = path.toFile();
                // Aplicamos el filtro manualmente
                if (archivo.isFile() && filtro.accept(directorio, archivo.getName())) {
                    System.out.println(archivo.getName());
                }
            }

            stream.close();

        } catch (IOException e) {
            System.out.println("Error al leer el directorio: " + e.getMessage());
        }
    }
}
