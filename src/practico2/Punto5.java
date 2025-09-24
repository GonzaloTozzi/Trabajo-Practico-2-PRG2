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
public class Punto5 {
     public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int numero;
        int sumaPares = 0;
        
        do {
            System.out.println("Ingrese un numero(0 para terminar): ");
            numero = scanner.nextInt();
            
            if (numero %2 == 0 && numero != 0){
                sumaPares += numero;
            }
            
            
        } while (numero != 0); 
        
         System.out.println("La suma de numeros pares es: "+ sumaPares);
        
    }
    
}
