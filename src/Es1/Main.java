package Es1;

import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        int[] intArray = new int[5];
        for (int i = 0; i < intArray.length; i++) {
            int num = (int) (Math.random() * 10) + 1;

            intArray[i] += num;
        }

        System.out.println(Arrays.toString(intArray));

        Scanner scanner = new Scanner(System.in);
        int value;
        int position;

        while (true) {
//            value
            System.out.println("Inserisci un valore numerico intero:");
            System.out.println("Inserisci 0 per uscire.");
            try {
                value = Integer.parseInt(scanner.nextLine());
                if (value == 0) {
                    break;
                }
            } catch (NumberFormatException e) {
                System.out.println("Inserire un valore numerico!");
                continue;
            }
            ;

//           position
            System.out.println("inserisci la posizione nell'array (da 1 a 5):");
            System.out.println("Inserisci 0 per uscire.");
            position = Integer.parseInt(scanner.nextLine());

            try {
                position = Integer.parseInt(scanner.nextLine());
                if (position == 0) {
                    break;
                }
            } catch (NumberFormatException e) {
                System.out.println("Inserire un valore numerico!");
                continue;
            }
            ;

            try {
                intArray[position - 1] = value;
                System.out.println(("Nuovo array: " + Arrays.toString(intArray)));
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Posizione inserita non esistente!");
            }


        }
        ;
    }
}
