package com.mycompany.practicadecamposemana2;

import java.util.Scanner;

public class Practicadecamposemana2 {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        
        // CASO 1: Datos iniciales
        System.out.print("Ingrese precio base: ");
        double precio = teclado.nextDouble();
        
        // CASO 2: Cálculo agregado en la rama secundaria
        double igv = precio * 0.18;
        double total = precio + igv;
        
        // Resultados finales
        System.out.println("Precio: " + precio);
        System.out.println("IGV (18%): " + igv);
        System.out.println("Total final con IGV: " + total);
        
        teclado.close();
    }
}
