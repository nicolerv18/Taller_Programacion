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
public class Ejercicio4 {
    public static void main(String[] args) {
                 System.out.println("Ingrese los grado en celsius ");
                 Scanner sc = new Scanner(System.in);
                 double gradosc = sc.nextDouble();
                 double fhare = (gradosc * 9/5) + 32 ; 
                 System.out.println("Los grados en Fharenheint: " + fhare);
                 
    }
    
}
