/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.taller_programacion4;

/**
 *
 * @author Niki
 */
public class Ejercicio4 {
    public static void main(String[] args) {
        int pares = 0;
        for (int i = 1; i <= 50; i++) {
            if (i % 2 == 0) pares++;
        }
        System.out.println("Cantidad de pares: " + pares);
    }
}
