/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package taller_programacion2;
import java.util.Scanner;

/**
 *
 * @author Niki
 */
public class Taller_Programacion2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc1= new Scanner(System.in);
        System.out.println("Ingrese los numeros");
        
        byte numero1 =sc1.nextByte();
        byte numero2 = sc1.nextByte();
        
        int  Sum = numero1 + numero2;
        int muli = numero1 * numero2;
        int rest;
        int div;
         
        if ( numero1 >= numero2 ){
        
         rest = numero1 - numero2;  
         div = numero1 / numero2 ;
    } else{
             rest = numero2 -numero1;
             div = numero2 / numero1;
            }
        
        
       System.out.println("La suma de los numeros es: "+ Sum + "\n" +
       "La resta de los numeros es: " + rest + "\n" +
               "La multiplicacion de los numeros es: " + muli + "\n" +
               "La division es: " + div);
        
    }
    
}
