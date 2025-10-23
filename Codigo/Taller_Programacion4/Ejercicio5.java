/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.taller_programacion4;

/**
 *
 * @author Niki
 */
import java.util.Scanner;

public class Ejercicio5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("¿Cuántas notas desea ingresar? ");
        int n = sc.nextInt();
        double suma = 0;
        for (int i = 1; i <= n; i++) {
            System.out.print("Nota " + i + ": ");
            suma += sc.nextDouble();
        }
        System.out.println("Promedio: " + (suma / n));
    }
}

