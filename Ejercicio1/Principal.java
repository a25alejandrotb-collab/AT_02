package Ejercicio1;

import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Dame la ruta que deses: ");
        String ruta = sc.nextLine();
        System.out.println("Dame la extension que deses: ");
        String extension = sc.nextLine();

        // 1) Usando la clase Filtrar (método estático)
        Filtrar.filtrar(ruta, extension);

        // 2) Usando FiltrarNombre con su método estático filtrar()
        FiltrarNombre.filtrar(ruta, extension);

        sc.close();
    }
}
