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
public class Ejercicio3 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.println("========== Identificar Números Primos ==========");
        System.out.print("Ingrese un número entero positivo: ");
        int numero = entrada.nextInt();

        if (numero <= 1) {
            System.out.println("El número " + numero + " NO es primo.");
            return;
        }

        boolean esPrimo = true;
        for (int i = 2; i * i <= numero; i++) {
            if (numero % i == 0) {
                esPrimo = false;
                break;
            }
        }

        if (esPrimo) {
            System.out.println("El número " + numero + " SÍ es primo.");
        } else {
            System.out.println("El número " + numero + " NO es primo.");
        }
    }
}
