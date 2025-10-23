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

public class Ejercicio2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arreglo = new int[10];
        for (int i = 0; i < 10; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            arreglo[i] = sc.nextInt();
        }
        int mayor = arreglo[0], menor = arreglo[0];
        for (int i = 1; i < 10; i++) {
            if (arreglo[i] > mayor) mayor = arreglo[i];
            if (arreglo[i] < menor) menor = arreglo[i];
        }
        System.out.println("Mayor: " + mayor + ", Menor: " + menor);
    }
}

