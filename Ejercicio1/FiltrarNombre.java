package Ejercicio1;

import java.io.File;
import java.io.FilenameFilter;

public class FiltrarNombre implements FilenameFilter {

    private static String extension;

    @Override
    public boolean accept(File dir, String name) {
        return name.endsWith(extension);
    }
    
    public static void filtrar(String ruta, String ext) {
        
    }
        
}
