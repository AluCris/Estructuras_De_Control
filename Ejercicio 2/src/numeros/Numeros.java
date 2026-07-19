/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package numeros;

import java.util.Scanner;

/**
 *
 * @author Cristopher André Sánchez Coronel
 */
public class Numeros {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n1, n2;
        double resultado;
        System.out.println("Ingrese el primer numero");
        n1 = sc.nextInt();
        System.out.println("Ingrese el segundo numero");
        n2 = sc.nextInt();
        
        resultado = n1+n2;
        System.out.println("Su suma es: " + resultado);
        resultado = n1-n2;
        System.out.println("Su resta es: " + resultado);
        resultado = n1*n2;
        System.out.println("Su multiplicacion es: " + resultado);
        resultado = (double) n1/n2;
        System.out.println("Su division es: " + resultado);
        resultado = n1%n2;
        System.out.println("Su residuo es: " + resultado);
    }
}