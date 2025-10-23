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
public class Ejercicio3 {
    public static void main(String[] args) {
        System.out.println("Ingrese el numero");
        Scanner sc= new Scanner(System.in);
        byte numero= sc.nextByte() ;
    
        if (numero >= 20 && numero <= 40){
            System.out.println("El numero " + numero+ " esta entre 20 y 40");
        }else {
            System.out.println("El numero "+ numero + " no esta entre 20 y 40");
        }
        
    }

    
}
