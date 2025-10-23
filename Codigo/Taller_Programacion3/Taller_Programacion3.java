/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package taller_programacion3;
import java.util.Scanner;

/**
 *
 * @author Niki
 */
public class Taller_Programacion3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        System.out.println("Ingrese el numero");
        Scanner sc = new Scanner(System.in);
        int numero = sc.nextByte();
        
        if (numero % 2 == 0 ){
            System.out.println("El numero es par");
            
        }else {
            System.out.println("El numero es impar");
        }
              
        
    }
    
}
