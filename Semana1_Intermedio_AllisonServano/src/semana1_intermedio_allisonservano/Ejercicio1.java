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
public class Ejercicio1 {
    public static void main(String[] args) {
       Scanner entrada = new Scanner(System.in);
       double saldo = 500.00;
       int opcion;

       do{
           System.out.println("========= CAJERO AUTOMATICO ========="); 
           System.out.println("1.Consultar saldo");
           System.out.println("2.Depositar");
           System.out.println("3. Retirar");
           System.out.println("4. Salir");
           System.out.println("=====================================");
           System.out.println("Selecccione una opcion: ");
           opcion = entrada.nextInt();
           
           switch (opcion) {
                case 1:
                    System.out.printf("Su saldo actual es: $%.2f%n", saldo);
                    break;
                case 2:
                    System.out.print("Ingrese cantidad a depositar: $");
                    double deposito = entrada.nextDouble();
                    if(deposito > 0){
                    saldo += deposito;
                    System.out.printf("Depósito exitoso. Nuevo saldo: $%.2f%n", saldo);
                    }else{
                        System.out.println("Monto invalido");
                    };
                    break;
                case 3:
                    System.out.print("Ingrese cantidad a retirar: $");
                    double retiro = entrada.nextDouble();
                    
                    if (retiro <= saldo && retiro > 0) {
                        saldo -= retiro;
                        System.out.printf("Retiro exitoso. Nuevo saldo: $%.2f%n", saldo);
                    } else {
                        System.out.println("Saldo insuficiente.");
                    }
                    break;
                case 4:
                    System.out.println("Gracias por usar el Cajero Automático.");
                    break;
                default:
                    System.out.println("Opción no válida. Intentalo de nuevo");
            }
       }while(opcion != 4);
    }
}
