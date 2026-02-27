package Ejercicio2;

import java.io.File;

public class ClasificaDirectorio {

    public static void segunExtension(String dir) {

        File file = new File(dir);
        File[] fileList = file.listFiles();
        for (File entry : fileList) {

            if (entry.isFile()) {
                String nombre = entry.getName();

                int indicePunto = nombre.lastIndexOf(".");
                String extension = nombre.substring(indicePunto + 1);
                extension = extension.toUpperCase();

                File rutaCarpetas = new File(dir, extension);

                if (!rutaCarpetas.exists()) {
                    boolean dirCreated = rutaCarpetas.mkdir();
                    System.out.println(dirCreated);
                } else {
                    System.out.println("El directorio " + extension + " ya ha sido creado");
                }

                boolean mover = entry.renameTo(new File(rutaCarpetas, nombre));

                if (mover) {
                    System.out.println("El fichero se ha movido al nuevo directorio");
                } else {
                    System.out.println("No se ha podido mover el fichero");
                }
            }
        }
    }

}
