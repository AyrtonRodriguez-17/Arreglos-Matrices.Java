
import java.util.Scanner;

/**
 * @author Airton Jimmy Rodriguez Bravo
 */
public class ejercicio7 {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int[][] matriz = new int[4][4];
        int suma = 0;

        for (int i = 0; i < 4; i++) {

            for (int j = 0; j < 4; j++) {

                System.out.print("Ingrese el valor de la fila " + i
                        + " columna " + j + ": ");

                matriz[i][j] = entrada.nextInt();

                suma = suma + matriz[i][j];
            }
        }

        System.out.println("\nSuma total de todos los elementos: " + suma);

        entrada.close();
    }
}
