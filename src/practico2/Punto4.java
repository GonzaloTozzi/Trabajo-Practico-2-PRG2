/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practico2;

import java.util.Scanner;

/**
 *
 * @author Gonzalo
 */
public class Punto4 {
    public static void main(String[] args) {
        Scanner  scanner = new Scanner(System.in);
        
        double precio, precioDescuento;
        char categoria;
        
        System.out.println("Ingrese el precio del producto: ");
        precio = scanner.nextDouble();
        scanner.nextLine();
        
        System.out.println("Ingrese la categoria del producto(A, B, C): ");
        categoria = Character.toUpperCase(scanner.nextLine().charAt(0));
        
        switch(categoria){
            case 'A' -> {
                precioDescuento = precio - precio*0.10;
                System.out.println("Precio Original:" + precio);
                System.out.println("Descuento del 10% aplicado");
                System.out.println("Precio final: " + precioDescuento);
            }
            
            case 'B' -> {
                precioDescuento = precio - precio*0.15;
                System.out.println("Precio Original:" + precio);
                System.out.println("Descuento del 15% aplicado");
                System.out.println("Precio final: " + precioDescuento);
            }
                
            case 'C' -> {
                precioDescuento = precio - precio*0.20;
                System.out.println("Precio Original:" + precio);
                System.out.println("Descuento del 20% aplicado");
                System.out.println("Precio final: " + precioDescuento);
            }
                
            default -> System.out.println("Categoria inexistente");
                
            }
        }      
        
        
        
        
        
    }
    

