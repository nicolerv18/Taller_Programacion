/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package taller_programacion2;
import java.util.Scanner;

/**
 *
 * @author Niki
 */
public class Ejercicio3 {
         public static void main(String[] args) {
                 System.out.println("Ingrese el valor del producto");
                 Scanner sc = new Scanner(System.in);
                 double precio = sc.nextDouble();
                 double total = precio * 0.19;
                 
                 System.out.println("El precio con IVA es: " + total );
         }
         
    
}
