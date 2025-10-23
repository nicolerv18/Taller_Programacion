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
public class ejercicio2 {
    public static void main(String[] args) {
        System.out.println("Ingrese su edad");
        Scanner sc1 = new Scanner (System.in);
         byte numero = sc1.nextByte();
        System.out.println("Ingrese su nacionalidad");
        Scanner sc2 = new Scanner (System.in);
        
        
        String nacionalidad = sc2.nextLine();
        
        if ( nacionalidad.equalsIgnoreCase("Colombiana")){        
        if (numero >= 18){
            System.out.println("Es mayor de edad");
            
        } else {
            System.out.println("Es menor de edad");
        }
                
      } else {
            if (numero >= 21){
            System.out.println("Es mayor de edad");
            
        } else {
            System.out.println("Es menor de edad");
        }
            
        }
        
        
        
        
        
        
        
        }
            
           
            
        
   
    
    }
    

