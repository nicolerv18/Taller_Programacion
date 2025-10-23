/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.taller_programacion6;

/**
 *
 * @author Niki
 */
public class persona {
    private String nombre ;
    private byte edad;
    
    public persona( String nombre, byte edad){
        this.nombre=nombre;
        this.edad=edad;  
    }
     
    public void MayorEdad(){
        if ( edad >= 18 ){
            System.out.println("Es mayor de edad");
        }else {
            System.out.println("Es menor de edad");
        }
    }
    
    
   public static void main(String[] args) {
        persona persona1= new persona("Nicole",(byte)19);
        persona1.MayorEdad();
        
    }

    
}

 
