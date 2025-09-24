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
public class Punto6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int positivos = 0;
        int negativos = 0;
        int ceros = 0;
        int num;
        
         for (int i = 1; i <= 10; i++) {
            System.out.println("Ingrese el numero " + i + ": ");
            num = scanner.nextInt();            
            
            if(num > 0) {
                positivos++; 
            } else if (num < 0) {
                negativos++;
            } else if (num == 0){
                ceros++;
            }
        }
         
        System.out.println("la cantidad de positivos es: "+ positivos);
        System.out.println("la cantidad de negativos es: "+ negativos);
        System.out.println("la cantidad de ceros es: "+ ceros);
        
    }
}
