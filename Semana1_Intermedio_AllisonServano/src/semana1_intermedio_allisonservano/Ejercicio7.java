/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package semana1_intermedio_allisonservano;

import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author DFABD
 */
public class Ejercicio7 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        Random random = new Random();
        
        // Genera un número aleatorio entre 1 y 100
        int numeroSecreto = random.nextInt(100) + 1;
        int intento;
        int contadorIntentos = 0;

        System.out.println("======== Adivinar el Número (1 al 100) ========");
        
        do {
            System.out.print("Ingresa tu intento: ");
            intento = entrada.nextInt();
            contadorIntentos++;

            if (intento < numeroSecreto) {
                System.out.println("Demasiado bajo.");
            } else if (intento > numeroSecreto) {
                System.out.println("Demasiado alto.");
            }
            
        } while (intento != numeroSecreto);

        System.out.printf("¡Felicidades! Lo lograste en %d intentos. El número era %d.%n", 
                          contadorIntentos, numeroSecreto);
    }
}
