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
public class Ejercicio4 {
     public static void main(String[] args) {
         System.out.println("Ingrese la nota del estudiante: ");
         Scanner sc = new Scanner(System.in);
         float nota = sc.nextFloat();
         
         System.out.println("Ingrese el porcentaje de asistencia del estudiante");
         Scanner sc1= new Scanner(System.in);
         Byte porcentaje = sc1.nextByte();
         
         if (nota >= 3.0 && porcentaje >= 80 ){
             System.out.println("El estudiante aprobo");
     } else {
            System.out.println("El estudiante no aprobo");
         }
     }
    
    
}
