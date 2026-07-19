/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio.pkg10;

import java.util.Scanner;
/**
 *
 * @author Cristopher André Sánchez Coronel
 */
public class Ejercicio10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numero;
        int suma = 0;
        double promedio;
        
        for (int i = 1; i <= 10; i++){
            System.out.println("Ingrese numero " + i + ":");
            numero = sc.nextInt();
            suma +=numero;
        }
            promedio =(double)suma/10;
            System.out.println("La suma es: " + suma);
            System.out.println("El promedio es: " + promedio);   
    }
}