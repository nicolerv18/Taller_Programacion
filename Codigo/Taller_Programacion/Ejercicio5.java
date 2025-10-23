/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.taller_programacion;
import java.util.Scanner;

/**
 *
 * @author Niki
 */
public class Ejercicio5 {
     public static void main(String[] args) {
         System.out.println("Ingrese el año para saber si es bisiesto");
         Scanner sc= new Scanner (System.in);
         int año = sc.nextInt();
         
       
     if (año % 4 == 0 && año % 100 != 0) {
         System.out.println("El año es bisiesto");
         }else {
         System.out.println("El año no es bisiesto");
     }
     }
    
    
    
}
