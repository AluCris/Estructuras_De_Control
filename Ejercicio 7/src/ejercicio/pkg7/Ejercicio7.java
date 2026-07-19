/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio.pkg7;

import java.util.Scanner;
/**
 *
 * @author Cristopher André Sánchez Coronel
 */
public class Ejercicio7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numero;
        int suma = 0;
        int contador = 0;
        
        do{
            System.out.println("Ingrese un numero");
            numero = sc.nextInt();
        
             if (numero >= 0) {
                 suma += numero;
                 contador++;
             }
        } while (numero >= 0);
        System.out.println("Cantidad de numeros ingresados: " + contador);
        System.out.println("Suma total: " + suma);   
    }
}