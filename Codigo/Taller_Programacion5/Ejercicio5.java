/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.taller_programacion5;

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
        double[] notas = new double[n];
        int aprobadas = 0;
        for (int i = 0; i < n; i++) {
            System.out.print("Nota " + (i + 1) + ": ");
            notas[i] = sc.nextDouble();
            if (notas[i] >= 3.0) aprobadas++;
        }
        System.out.println("Notas aprobadas: " + aprobadas);
    }
}
