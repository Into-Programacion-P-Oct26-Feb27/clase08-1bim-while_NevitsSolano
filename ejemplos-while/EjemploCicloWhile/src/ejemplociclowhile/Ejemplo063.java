/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejemplociclowhile;

import java.util.Locale;
import java.util.Scanner;

/**
 *
 * @author steve
 */
public class Ejemplo063 {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);

        boolean bandera = true;

        String pais;
        String capital;
        String reporte;

        while (bandera == true) {
            System.out.println("Ingrese un país");
            pais = entrada.nextLine();

            System.out.println("Ingrese un país");
            capital = entrada.nextLine();

            reporte = String.format("%s%s\t%s\n",reporte, pais, capital);
            String salir;
            System.out.println("Desea salir del ciclo, Ingrese si.");
            salir = entrada.nextLine();

            if (salir.equals("si")) {
                bandera = false;

                System.out.printf("%s\n", reporte);

            }
        }
    }
}


/*
Este ejercicio nos permite determinar si el ciclo continúa ejecutandose y
repetiendose infinitamente o a traves de una condición dada podemos finalizar y
salir del ciclo.
 */
