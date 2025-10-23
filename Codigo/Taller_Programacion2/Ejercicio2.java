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
public class Ejercicio2 {
    
     public static void main(String[] args) {
    System.out.println("Ingrese el radio del circulo");
    Scanner sc= new Scanner(System.in);
    double radio = sc.nextDouble();
    double area = Math.PI * Math.pow(radio, 2);
      double perimetro = 2 * Math.PI * radio;
      
      System.out.println("El area del circulo es: " + area + "\n"+ 
              "El perimetro del circulo es: " + perimetro);


    
    
    
    
     }
            
    
}
