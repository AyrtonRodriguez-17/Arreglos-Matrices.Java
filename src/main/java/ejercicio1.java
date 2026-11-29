import java.util.Scanner;

/**
 * @author Airton Jimmy Rodriguez Bravo
 */
public class ejercicio1 {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int[] numeros = new int[10];

        for (int i = 0; i < 10; i++) {
            System.out.print("Ingrese el numero en la posicion " + i + ": ");
            numeros[i] = entrada.nextInt();
        }

        System.out.println("\n--- ELEMENTOS DEL ARREGLO ---");

        for (int i = 0; i < 10; i++) {
            System.out.println("Posicion " + i + ": " + numeros[i]);
        }

        entrada.close();
    }
}
