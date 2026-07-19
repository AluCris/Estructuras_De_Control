/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package edad;

import java.util.Scanner;

/**
 *
 * @author Cristopher André Sánchez Coronel
 */
public class Edad {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int edad;
        System.out.println("Ingrese su edad");
        edad = sc.nextInt();
        if (edad >= 18){
            System.out.println("Usted es mayor de edad");
        }
    }
    
}