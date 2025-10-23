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

public class Ejercicio4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arreglo = new int[5];
        for (int i = 0; i < 5; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            arreglo[i] = sc.nextInt();
        }
        System.out.print("Arreglo invertido: ");
        for (int i = 4; i >= 0; i--) {
            System.out.print(arreglo[i] + " ");
        }
    }
}
