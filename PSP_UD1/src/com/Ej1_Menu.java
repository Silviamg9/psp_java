package com;

import java.util.Scanner;

public class Ej1_Menu {

    public static void main(String[] args) throws Exception {
    	Scanner sc = new Scanner(System.in);
        int opcion;

        System.out.println("==== MENÚ DEL SISTEMA ====");
        System.out.println("1. Mostrar procesos activos");
        System.out.println("2. Mostrar espacio en disco");
        System.out.println("3. Ver dirección IP");
        System.out.println("4. Salir");
        System.out.print("Elige una opción: ");
        
        opcion = sc.nextInt();
        sc.nextLine();
        
        switch (opcion) {
            case 1:
                if (Utils.isWindows()) {
                    Ej1_InheritIO.main(new String[] { "cmd", "/c", "tasklist" });
                } else {
                    Ej1_InheritIO.main(new String[] { "ps", "-e" });
                }
                break;
            case 2:
                if (Utils.isWindows()) {
                    Ej1_InheritIO.main(new String[] { "cmd", "/c", "wmic logicaldisk get size,freespace,caption" });
                } else {
                    Ej1_InheritIO.main(new String[] { "df", "-h" });
                }
                break;
            case 3:
                if (Utils.isWindows()) {
                    Ej1_InheritIO.main(new String[] { "cmd", "/c", "ipconfig" });
                } else {
                    Ej1_InheritIO.main(new String[] { "ip", "a" });
                }
                break;
            case 4:
                System.out.println("Saliendo...");
                break;
            default:
                System.out.println("Opción no válida");
        }

    }
}

