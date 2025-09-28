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
public class Ejercicio5 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.println("=========== Calculador de Factorial (n!) ===========");
        System.out.print("Ingrese un número entero no negativo: ");
        int n = entrada.nextInt();

        if (n < 0) {
            System.out.println("Factorial solo para números no negativos.");
            return;
        }

        // Usamos long para evitar desbordamiento con números moderadamente grandes
        long factorial = 1;

        for (int i = n; i >= 1; i--) {
            factorial *= i;
        }
        
        System.out.println("El factorial de " + n + " es: " + factorial);
    }
}
