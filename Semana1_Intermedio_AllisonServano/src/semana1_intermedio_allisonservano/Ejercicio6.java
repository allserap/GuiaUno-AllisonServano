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
public class Ejercicio6 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.println("============== Estadísticas de Calificaciones ==============");
        System.out.print("Ingrese el número de estudiantes (N): ");
        int nEstudiantes = entrada.nextInt();

        if (nEstudiantes <= 0) {
            System.out.println("El número de estudiantes debe ser positivo.");
            return;
        }

        double sumaNotas = 0;
        double notaMasAlta = 0;
        double notaMasBaja = 101; // Valor inicial mayor que la nota máxima posible

        System.out.println("--- Ingreso de Notas ---");

        for (int i = 1; i <= nEstudiantes; i++) {
            System.out.print("Ingrese la nota del estudiante #" + i + ": ");
            double nota = entrada.nextDouble();

            sumaNotas += nota;

            if (nota > notaMasAlta) {
                notaMasAlta = nota;
            }

            if (nota < notaMasBaja) {
                notaMasBaja = nota;
            }
        }

        double promedioGeneral = sumaNotas / nEstudiantes;

        System.out.println("\n--- Resultados ---");
        System.out.printf("Promedio General: %.2f%n", promedioGeneral);
        System.out.printf("Nota Más Alta: %.2f%n", notaMasAlta);
        System.out.printf("Nota Más Baja: %.2f%n", notaMasBaja);
    }
}
