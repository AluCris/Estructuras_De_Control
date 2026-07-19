/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio.pkg11;

import java.util.Scanner;
/**
 *
 * @author Cristopher André Sánchez Coronel
 */
public class Ejercicio11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numero;
        int menor = 9999;
        int mayor = -9999;
        
       for (int i = 1; i <= 10; i++){
        System.out.println("Ingrese el numero " + i + ":");
        numero = sc.nextInt();
        if (numero > mayor){
            mayor = numero;
        }
        if (numero < menor){
            menor = numero;
        }
       }
        System.out.println("El numero mayor es: " + mayor);
        System.out.println("El numero menor es: " + menor);
    }
}