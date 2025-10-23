/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.taller_programacion6;

/**
 *
 * @author Niki
 */
public class Producto {
    private String nombre;
    private int cantidad;
    private double precio;
    
    public Producto(String nombre, int cantidad, double precio){
        this.nombre= nombre;
        this.cantidad=cantidad;
        this.precio=precio; 
    }
    
   public void Calculartotal(){
       precio = cantidad * precio;
       System.out.println("El total de la compra: " + precio);  
   }
   
   public void AplicarDescuento( double descuento){
       
       double totally= precio - ( precio * (descuento/100));
       System.out.println("Precio con descuento: " + totally);
       
   }
    public static void main(String[] args) {
        Producto pro1= new Producto( "Jabon", (int) 3 , (double) 2.000);
        pro1.Calculartotal();
        pro1.AplicarDescuento(20);
    }
}
