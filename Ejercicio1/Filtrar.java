package Ejercicio1;

import java.io.File;

/* En este archivo lo que hago mirar un directorio a traves de una ruta
miro si la ruta coincide con un directorio que exista en mi equipo y ademas compruebo que sea un directorio, si no es ninguno nos indicara que a ruta no es valida y finalizara
si todo es valido nos guardara todos los archivos en un array de tipo file
 */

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
