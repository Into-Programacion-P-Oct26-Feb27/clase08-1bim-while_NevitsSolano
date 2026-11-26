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
        String reporte = "";
        int contador = 0;

        while (bandera == true) {
            System.out.println("Ingrese un país");
            pais = entrada.nextLine();

            System.out.println("Ingrese una capital");
            capital = entrada.nextLine();

            reporte = String.format("%s%s\t%s\n", reporte, pais, capital);
            contador = contador + 1;
            String salir;
            System.out.println("Desea salir del ciclo, Ingrese si.");
            salir = entrada.nextLine();

            
            if (salir.equals("si")) {
                bandera = false;

                reporte = String.format("%sTotal paises ingresados %d\n", reporte, contador);
                System.out.printf("%s\n", reporte);
            }
        }
    }
}
