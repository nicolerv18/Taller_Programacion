package taller_programacion3;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.Scanner;
/**
/**
 *
 * @author Niki
 */
public class Ejercicio2 {
    public static void main(String[] args) {
        System.out.println("Ingrese su edad");
        Scanner sc1 = new Scanner (System.in);
        byte numero = sc1.nextByte();
        
        if (numero >= 18){
            System.out.println("Es mayor de edad");
            
        } else {
            System.out.println("Es menor de edad");
        }
        }
    
    }
    

