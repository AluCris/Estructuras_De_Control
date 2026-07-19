/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio.pkg8;

import java.util.Scanner;
/**
 *
 * @author Cristopher André Sánchez Coronel
 */
public class Ejercicio8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String clave;
        do{
            System.out.println("Ingrese la clave");
            clave = sc.nextLine();
            
        }while (!clave.equals("java2026"));
                System.out.println("Acceso concedido");
    }   
}