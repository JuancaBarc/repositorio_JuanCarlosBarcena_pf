/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import java.util.Scanner;

public class ProjectoFinal {
    
    public static void main(String[] args) {
        //declarando variables
        String nombre;
        double compra1, compra2, compra3, tc, promedio, igv;
        Scanner lectura = new Scanner(System.in);

        //entrada de datos
        System.out.print("Ingresar nombre del cliente: ");
        nombre = lectura.nextLine();

        System.out.print("Ingresar compra 1: ");
        compra1 = lectura.nextDouble();
        
        System.out.print("Ingresar compra 2: ");
        compra2 = lectura.nextDouble();
        
        System.out.print("Ingresar compra 3: ");
        compra3 = lectura.nextDouble();

        //proceso de datos
        tc = compra1 + compra2 + compra3;
        promedio = tc / 3;
        igv = tc * 0.18;
        
        //salida de datos
        System.out.println("\n--- Resultados ---");
        System.out.println("Nombre de cliente: " + nombre);
        System.out.println("Total compra: " + tc);
        System.out.println("Promedio de compra: " + promedio);
        System.out.println("Igv de la compra: " + igv);
        
    }
}
