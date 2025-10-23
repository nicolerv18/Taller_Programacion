/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.taller_programacion6;

/**
 *
 * @author Niki
 */
public class Rectangulo {
    private double base;
    private double altura;
    
    public Rectangulo( double base, double altura){
        this.altura=altura;
        this.base=base;  
    }
    
    public void CalcularArea(){
        double area;
        area= base* altura;
        System.out.println("El area es: " +area);
    }
    
    
   public void CalcularPerimetro(){
       double perimetro;
       perimetro = (base * 2 )+ (altura* 2 );
       System.out.println("El perimetro es: " + perimetro);
   }
   
   public static void main(String[] args) {
        Rectangulo rect1= new Rectangulo( (double)2, (double) 3);
        rect1.CalcularArea();
        rect1.CalcularPerimetro();
        
        
        
   }
}
