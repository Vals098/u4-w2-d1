package Es2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {


        Scanner scanner = new Scanner(System.in);

        try {
            System.out.println("Programma per il calcolo del consumo.");
            System.out.println("Inserisci il numero di km:");
//int approssima il risultato
            //       int km = Integer.parseInt(scanner.nextLine());
            double km = Double.parseDouble(scanner.nextLine());

            System.out.println("Inserisci il numero di litri:");
            //      int liters = Integer.parseInt(scanner.nextLine());
            double liters = Double.parseDouble(scanner.nextLine());

//            altrimenti con double non entra mai in ArithmeticException e consumo torna Infinity
            if (liters == 0) {
                throw new ArithmeticException();
            }
            ;

//            int consumo = km / liters;
            double consumo = km / liters;
            System.out.println("Consumo: " + consumo);
        } catch (ArithmeticException e) {
            System.out.println("0 litri non è un valore accettabile!");
        } catch (NumberFormatException e) {
            System.out.println("Inserire un valore numerico!");
        }
    }

}
