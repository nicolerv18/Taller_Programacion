/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.taller_programacion6;

/**
 *
 * @author Niki
 */
public class CuentaBacanria {
    
    private String titular; 
    private double saldo;
    
    public CuentaBacanria( String titular, double saldo){
        this.titular=titular;
        this.saldo=saldo;
        
    }
    
    
    public void Depositar(double monto){
       if (monto > 0){
           monto = monto + saldo;
           System.out.println("El deposito fue realizado con exito" );
       }else {
          System.out.println("El monto debe de ser positivo");
       }
        
   System.out.println("Su saldo es de: " + monto);
}
     public static void main(String[] args) {
         CuentaBacanria cb= new CuentaBacanria( "Nicole ", (double) 1300000);
         cb.Depositar(200);
     }
}

