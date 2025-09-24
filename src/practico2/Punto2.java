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
public class Punto2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int num1, num2, num3, mayor;
        
        System.out.println("Ingrese el primer numero : ");
        num1 = scanner.nextInt();
        System.out.println("Ingrese el segundo numero: ");
        num2 = scanner.nextInt();
        System.out.println("Ingrese el tercer numero: ");
        num3 = scanner.nextInt();
        
        mayor = num1;
        
        if (num2 > mayor){
            mayor = num2;
        }
        
        if (num3 > mayor){
            mayor = num3;
        }
        
        System.out.println("El numero mayor es: " + mayor);
    }
}
