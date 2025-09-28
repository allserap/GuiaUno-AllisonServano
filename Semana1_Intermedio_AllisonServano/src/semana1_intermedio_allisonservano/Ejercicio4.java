/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package semana1_intermedio_allisonservano;

import java.util.Scanner;

/**
 *
 * @author DFABD
 */
public class Ejercicio4 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.println("=========== Serie Fibonacci ===========");
        System.out.print("Ingrese la cantidad de términos (n): ");
        int n = entrada.nextInt();

        if (n <= 0) {
            System.out.println("Debe ingresar un número positivo.");
            return;
        }

        long t1 = 0, t2 = 1;

        System.out.println("\nSerie Fibonacci (" + n + " términos):");

        for (int i = 1; i <= n; ++i) {
            if (i > 1) {
                System.out.print(", ");
            }
            System.out.print(t1);

            // Calcular el siguiente término
            long siguienteTermino = t1 + t2;
            
            // Actualizar t1 y t2
            t1 = t2;
            t2 = siguienteTermino;
        }
        System.out.println();
    }
}
