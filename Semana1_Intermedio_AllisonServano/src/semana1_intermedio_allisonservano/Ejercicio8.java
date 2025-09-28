/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package semana1_intermedio_allisonservano;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author DFABD
 */

// Clase simple para representar un Producto
class ProductoSimple {
    String nombre;
    double precio;
    int cantidad;

    public ProductoSimple(String nombre, double precio, int cantidad) {
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
    }
}

public class Ejercicio8 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        // Usamos ArrayList para almacenar la lista de productos
        ArrayList<ProductoSimple> inventario = new ArrayList<>();
        int opcion;

        System.out.println("============= Sistema Básico de Inventario =============");

        do {
            System.out.println("\n--- Menú ---");
            System.out.println("1. Registrar producto");
            System.out.println("2. Mostrar productos registrados");
            System.out.println("3. Calcular el valor total");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = entrada.nextInt();
            entrada.nextLine(); // Consumir el salto de línea

            switch (opcion) {
                case 1:
                    System.out.println("\n--- REGISTRO ---");
                    System.out.print("Nombre del producto: ");
                    String nombre = entrada.nextLine();
                    System.out.print("Precio unitario: $");
                    double precio = entrada.nextDouble();
                    System.out.print("Cantidad en stock: ");
                    int cantidad = entrada.nextInt();
                    
                    inventario.add(new ProductoSimple(nombre, precio, cantidad));
                    System.out.println("✅ Producto registrado.");
                    break;
                
                case 2:
                    System.out.println("\n--- PRODUCTOS EN INVENTARIO ---");
                    if (inventario.isEmpty()) {
                        System.out.println("El inventario está vacío.");
                    } else {
                        for (ProductoSimple p : inventario) {
                            System.out.printf("Nombre: %s | Precio: $%.2f | Cantidad: %d%n", 
                                              p.nombre, p.precio, p.cantidad);
                        }
                    }
                    break;

                case 3:
                    double valorTotal = 0;
                    for (ProductoSimple p : inventario) {
                        valorTotal += (p.precio * p.cantidad);
                    }
                    System.out.printf("\n?Valor total del inventario: $%.2f%n", valorTotal);
                    break;

                case 4:
                    System.out.println("Saliendo del Sistema de Inventario.");
                    break;
                
                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 4);
    }
}
