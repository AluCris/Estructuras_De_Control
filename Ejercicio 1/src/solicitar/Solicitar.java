/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package solicitar;

import java.util.Scanner;

/**
 *
 * @author Cristopher André Sánchez Coronel
 */
public class Solicitar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int  edad;
        String nombre, carrera;
        double estatura;
                
        System.out.println("Ingrese su nombre");
        nombre = sc.nextLine();
        
        System.out.println("Ingrese su edad");
        edad = sc.nextInt();
        
        sc.nextLine(); 
        
        System.out.println("Ingrese su carrera");
        carrera = sc.nextLine();
        
        System.out.println("Ingrese su estatura");
        estatura = sc.nextDouble();
        
        System.out.println("--- Datos Ingresados ---");
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Carrera: " + carrera);
        System.out.println("Estatura: " + estatura);
    }
}