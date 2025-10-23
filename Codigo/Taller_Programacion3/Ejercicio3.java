/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package taller_programacion3;
import java.util.Scanner;

/**
 *
 * @author Niki
 */
public class Ejercicio3 {
     public static void main(String[] args) {
         System.out.println("Ingrese el la cantida de productos comprados");
         Scanner sc= new Scanner (System.in);
         byte productos = sc.nextByte();
         double total =0;
         
         
        for( int i= 0; i < productos; i++){
            
            System.out.println("Ingerse el precio del producto: " +(i+1));
            double precio = sc.nextDouble();
             total = total + precio;
            
        }
        
        if (total > 100.000){
            
             
            total = total * 0.90;
              
        }
        System.out.println("El precio total de ,la compra es: " + total);
         
             
         
         
     }
   
    
    
    
}
