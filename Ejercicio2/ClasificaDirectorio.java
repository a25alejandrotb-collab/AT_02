package Ejercicio2;

import java.io.File;

public class ClasificaDirectorio {

    public static void segunExtension(String dir) {

        File file = new File(dir);
        File[] fileList = file.listFiles();
        for (File entry : fileList) {

            if (entry.isFile()) {
                String ruta = entry.getAbsolutePath();
                String extension = ruta;
                extension.toUpperCase();
                File rutaCarpetas = new File(ruta + "/" + extension);

                if (rutaCarpetas.isDirectory()) {
                    boolean dirCreated = rutaCarpetas.mkdir();
                    System.out.println(dirCreated);
                } else {
                    System.out.println("El directorio " + extension + " ya ha sido creada");
                }

                boolean mover = entry.renameTo(rutaCarpetas);

                if (mover) {
                    System.out.println("El fichero se ha movido al nuevo directorio");
                } else {
                    System.out.println("No se ha podido mover el fichero");
                }
            }

        }
    }

}
