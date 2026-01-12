package Es1.java;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        int[] numeri = new int[5];
        for (int i = 0; i < numeri.length; i++) {
            numeri[i] = random.nextInt(11);
        }

        System.out.println("Array iniziale: " + Arrays.toString(numeri));

        while (true) {
            System.out.println("Inserisci un nuovo valore, 0 per uscire");
            int numero = scanner.nextInt();

            if (numero == 0) {
                System.out.println("Programma terminato.");
                break;
            } else {
                numeri[3] = numero;
                System.out.println("Array nuovo: " + Arrays.toString(numeri));
            }

        }
        scanner.close();
    }
}
