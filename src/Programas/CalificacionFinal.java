/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Programas;

import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class CalificacionFinal {
    


public static void main(String[] args) {
    Scanner leer = new Scanner(System.in);
    String nombre;
    double nota1, nota2, nota3;
    double promedio;
    System.out.print("Ingrese el nombre del alumno: ");
    nombre = leer.nextLine();
    System.out.print("Ingrese la primera nota: ");
    nota1 = leer.nextDouble();
    System.out.print("Ingrese la segunda nota: ");
    nota2 = leer.nextDouble();
    System.out.print("Ingrese la tercera nota: ");
    nota3 = leer.nextDouble();
    promedio = (nota1 + nota2 + nota3) / 3;
    System.out.println("\nAlumno: " + nombre);
    System.out.println("Nota 1: " + nota1);
    System.out.println("Nota 2: " + nota2);
    System.out.println("Nota 3: " + nota3);
    System.out.println("Promedio: " + promedio);
}
}