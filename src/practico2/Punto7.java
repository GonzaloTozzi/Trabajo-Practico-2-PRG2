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
public class Punto7 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int nota;
        
        do {
            System.out.print("Ingrese una nota entre 0 y 10: ");
            nota = scanner.nextInt();
            
            if (nota < 0 || nota > 10) {
                System.out.println("Nota invalida. Intente de nuevo.");
            }
        } while (nota < 0 || nota > 10);
        
        System.out.println("La nota ingresada es: " + nota);
        
    }
    
}
