/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lab3p1_germanfigueroa;

import java.util.Scanner;

/**
 *
 * @author gafm2
 */
public class Lab3P1_GermanFigueroa {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int opcion = 0;
        do {
            Scanner entrada = new Scanner(System.in);
            System.out.println("BIENVENIDO AL MENU");
            System.out.println("1. Potencia");
            System.out.println("2. Sumatoria");
            System.out.println("3. Time Clock");
            System.out.println("0. Salir");
            System.out.println("Ingrese una opcion: ");
            opcion = entrada.nextInt();

            if (opcion == 1) {
                System.out.println("Potencia");

                System.out.println("Ingrese la base: ");
                int base = entrada.nextInt();
                System.out.println("Ingrese el exponente: ");
                int exponente = entrada.nextInt();

                int resultado = 1;

                if (exponente > 0) {
                    for (int i = 1; i <= exponente; i++) {
                        resultado *= base;
                    }
                }
                System.out.println("El resultado seria: " + resultado);
            }

            if (opcion == 2) {
                System.out.println("Sumatoria");

                System.out.println("Ingrese el limite: ");
                double lim = entrada.nextDouble();
                double resultado = 0;
                if (lim >= 0) {
                    for (double i = 0; i < lim; i++) {
                        resultado = Math.pow(-1, i) / (2 * i + 1);

                    }
                    resultado *= 4;
                    System.out.println("El resultado seria: " + resultado);

                } else {
                    System.out.println("El numero no debe ser 0");
                }

            }
            if (opcion == 3) {
                System.out.println("Time Clock");

                System.out.println("Ingrese el tamaño de un numero impar: ");
                int tamaño = entrada.nextInt();

                for (int i = 0; i <= tamaño; i++) {
                    for (int j = 0; j < i; j++) {
                        System.out.print(" ");

                    }
                    for (int j = 0; j < tamaño - 2 * i; j++) {
                        System.out.print(" * ");

                    }
                    System.out.print(" ");
                }
                for (int i = tamaño - 1; i >= 0; i++) {
                    for (int j = 0; j < i; j++) {
                        System.out.print(" ");
                    }
                    for (int j = 0; j < tamaño - 2 * i; j++) {
                        System.out.print("* ");
                    }
                    System.out.println(" ");
                }
            }

            if (opcion == 0) {
                System.out.println("Saliendo del programa");

            } else {
                System.out.println("Opcion invalida");
            }

        } while (opcion != 0);
    }
}
