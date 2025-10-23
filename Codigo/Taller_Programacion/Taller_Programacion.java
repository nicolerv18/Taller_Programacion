/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.taller_programacion;
import java.util.Scanner;


/**
 *
 * @author Niki
 */
public class Taller_Programacion{
    
    public static void main(String[] args) {
        
      System.out.println("Ingrese le numero");
      Scanner sc = new Scanner (System.in);
      Byte numero= sc.nextByte();
   
    if (numero > 10 && numero < 50 ){
    System.out.println("Verdadero");
    } else {
    System.out.println("Falso");

}
    }
}
