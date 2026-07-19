/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package calificacion;

import java.util.Scanner;
/**
 *
 * @author Cristopher André Sánchez Coronel
 */
public class Calificacion {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double calificacion;
        System.out.println("Ingrese su calificacion");
        calificacion = sc.nextDouble();
        if (calificacion >=9 && calificacion <= 10){
            System.out.println ("Excelente");
                    }else if (calificacion >= 8 && calificacion<=8.99){
                        System.out.println("Muy bueno");
                    }else if (calificacion >= 7 && calificacion <= 7.99){
                        System.out.println("Bueno");
                    }else if (calificacion >=5 && calificacion <= 6.99){
                        System.out.println("Regular");
                    }else if (calificacion >= 0 && calificacion <= 4.99){
                        System.out.println("Deficiente");
                    }
    }
}