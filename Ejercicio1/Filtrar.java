package Ejercicio1;

import java.io.File;
import java.io.FilenameFilter;

public class Filtrar {
    public static void filtrar(String ruta, String extension) {
        File directorio = new File(ruta);
        FilenameFilter filtro = new FiltrarNombre(extension);
        String[] nombres = directorio.list(filtro);
        for (String nombre : nombres) System.out.println(nombre);
    }
}
