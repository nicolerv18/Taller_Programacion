/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.taller_programacion6;
import java.util.Scanner;

/**
 *
 * @author Niki
 */
public class Estudiante {
    private String nombre;

    public Estudiante (String nombre ){
        this.nombre=nombre;

        
    }
    
    public void Calcularpromedio(){
        Scanner sc = new Scanner (System.in);
       System.out.println("Ingrese la cantidad de notas");
        
       double cant = sc.nextDouble();
       double suma=0;
       
       for( int i=0; i < cant; i++){
           System.out.println("Ingrese la nota: " +(i+1));
           double nota = sc.nextDouble();
           suma = suma + nota;  
       }
       
       double promedio = suma / cant;
       System.out.println("El promedio del estudiante "+ nombre + " es: " + promedio);
              
    }
    
    public static void main(String[] args) {
        Estudiante est1= new Estudiante("Nicole");
        est1.Calcularpromedio();
    }
}
