package CurrencyExchange;

import java.util.Locale;
import java.util.Scanner;

@SuppressWarnings("all")
public class CurrencyExchange {
    static void main() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Please, enter the number of mycoins you have: > ");
        double coins = Double.parseDouble(scanner.nextLine().trim().replace(',', '.'));

        System.out.print("Please, enter the exchange rate: > ");
        double rate = Double.parseDouble(scanner.nextLine().trim().replace(',', '.'));

        double total = coins * rate;
        System.out.printf(Locale.US, "The total amount of dollars: %.2f%n", total);

        scanner.close();
    }
}