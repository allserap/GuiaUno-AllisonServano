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
public class Ejercicio2 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int opcion;


        do {
            System.out.println("============ Calculadora Avanzada ============");
            System.out.println("1. Suma");
            System.out.println("2. Resta");
            System.out.println("3. Multiplicación");
            System.out.println("4. División");
            System.out.println("5. Potencia (x^y)");
            System.out.println("6. Raíz cuadrada");
            System.out.println("7. Salir");
            System.out.println("============================================");
            System.out.print("Seleccione una opción: ");
            opcion = entrada.nextInt();

            if (opcion == 7) break;

            double num1, num2;
            double resultado = 0;

            if (opcion >= 1 && opcion <= 5) {
                System.out.print("Ingrese el primer número: ");
                num1 = entrada.nextDouble();
                System.out.print("Ingrese el segundo número: ");
                num2 = entrada.nextDouble();
            } else if (opcion == 6) {
                System.out.print("Ingrese el número (radicando): ");
                num1 = entrada.nextDouble();
                num2 = 0; // No lo utilizamos en este caso
            } else {
                System.out.println("Opción no válida.");
                continue;
            }

            switch (opcion) {
                case 1: resultado = num1 + num2; break;
                case 2: resultado = num1 - num2; break;
                case 3: resultado = num1 * num2; break;
                case 4: 
                    if (num2 != 0) {
                        resultado = num1 / num2;
                    } else {
                        System.out.println("Error: División por cero.");
                        continue;
                    }
                    break;
                case 5: resultado = Math.pow(num1, num2); break;
                case 6: 
                    if (num1 >= 0) {
                        resultado = Math.sqrt(num1);
                    } else {
                        System.out.println("Error: Raíz de número negativo.");
                        continue;
                    }
                    break;
            }

            System.out.printf("Resultado: %.2f%n", resultado);

        } while (opcion != 7);
    }
}
