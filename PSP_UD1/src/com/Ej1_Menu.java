package com;

import java.util.Scanner;

public class Ej1_Menu {

    public static void main(String[] args) throws Exception {
    	Scanner sc = new Scanner(System.in);
        int opcion;
        String comando;

        do {
            System.out.println("\n--- MENÚ DEL SISTEMA ---");
            System.out.println("1. Mostrar procesos activos (ps -e)");
            System.out.println("2. Mostrar uso de memoria (free -h)");
            System.out.println("3. Mostrar espacio en disco (df -h)");
            System.out.println("4. Mostrar interfaces de red (ip a)");
            System.out.println("5. Mostrar usuarios conectados (who)");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = sc.nextInt();
            sc.nextLine(); // limpiar buffer

            comando = null;

            switch (opcion) {
                case 1:
                    comando = "ps -e";
                    break;
                case 2:
                    comando = "free -h";
                    break;
                case 3:
                    comando = "df -h";
                    break;
                case 4:
                    comando = "ip a";
                    break;
                case 5:
                    comando = "who";
                    break;
                case 6:
                    System.out.println("Saliendo del menú...");
                    break;
                default:
                    System.out.println("Opción no válida. Intente de nuevo.");
            }

            if (comando != null) {
                int returnCode = new ProcessBuilder("/bin/sh", "-c", comando)
                        .inheritIO() // muestra salida directamente
                        .start()
                        .waitFor();

                if (returnCode == 0) {
                    System.out.println("\nProceso ejecutado correctamente.\n");
                } else {
                    System.out.println("\nError al ejecutar el comando. Código: " + returnCode + "\n");
                }
            }

        } while (opcion != 6);

        sc.close();

    }
}

