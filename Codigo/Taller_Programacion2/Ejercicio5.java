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
public class Ejercicio5 {
    public static void main(String[] args) {
        System.out.println("Ingrese notas ");
        Scanner sc1= new Scanner (System.in);
        double num1 = sc1.nextDouble();
        Scanner sc2 = new Scanner (System.in);
        double num2 = sc2.nextDouble();
        Scanner sc3 = new Scanner (System.in);
        double num3 = sc3.nextDouble();
        
        double promedio = (num1 + num2 + num3 ) / 3;
        System.out.println("El promedio es: "+ promedio);
    
}
}