package Ejercicio1;

import java.io.File;

public class Filtrar {

    public static void filtrar(String ruta, String extension) {

        File directorio = new File(ruta);

        if (!directorio.exists() || !directorio.isDirectory()) {
            System.out.println("La ruta no es válida.");
            return;
        }

        File[] archivos = directorio.listFiles();

        for (File archivo : archivos) {
            if (archivo.isFile() && archivo.getName().endsWith(extension)) {
                System.out.println(archivo.getName());
            }
        }
    }
}
