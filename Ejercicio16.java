import java.util.Scanner;

public class Ejercicio16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numeros = new int[5];

        for (int i = 0; i < 5; i++) {
            System.out.print("Ingrese el numero " + (i + 1) + ": ");
            numeros[i] = sc.nextInt();
        }

        int mayor = Integer.MIN_VALUE;
        int segundo = Integer.MIN_VALUE;

        for (int i = 0; i < 5; i++) {
            if (numeros[i] > mayor) {
                segundo = mayor;
                mayor = numeros[i];
            } else if (numeros[i] < mayor && numeros[i] > segundo) {
                segundo = numeros[i];
            }
        }

        if (segundo == Integer.MIN_VALUE) {
            System.out.println("No existe un segundo numero mayor diferente.");
        } else {
            System.out.println("Mayor: " + mayor);
            System.out.println("Segundo mayor: " + segundo);
        }

        sc.close();
    }
}