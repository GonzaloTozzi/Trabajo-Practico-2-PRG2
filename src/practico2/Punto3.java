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
public class Punto3 {
     public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int edad;
        
         System.out.println("Ingrese su edad: ");
         edad = scanner.nextInt();
         
         if (edad < 12){
             System.out.println("Niño");
         }
         
         if (edad >= 12 && edad <= 17){
             System.out.println("Adolescente");
         }
         
         if (edad >= 18 && edad <=59){
             System.out.println("Adulto");
         }
         
         if (edad > 60) {
             System.out.println("Adulto mayor");
         }
        
    }
    
}
