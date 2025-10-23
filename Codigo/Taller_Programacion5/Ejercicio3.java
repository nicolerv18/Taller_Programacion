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

public class Ejercicio3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arreglo = new int[10];
        int positivos = 0, negativos = 0;
        for (int i = 0; i < 10; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            arreglo[i] = sc.nextInt();
            if (arreglo[i] > 0) positivos++;
            else if (arreglo[i] < 0) negativos++;
        }
        System.out.println("Positivos: " + positivos + ", Negativos: " + negativos);
    }
}
