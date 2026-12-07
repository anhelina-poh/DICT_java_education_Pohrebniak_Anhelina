package CurrencyExchange;

import java.util.Scanner;

@SuppressWarnings("all")
public class CurrencyExchange {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        RatesClient client = new RatesClient();

        System.out.print("> ");
        String baseCurrency = scanner.nextLine().trim().toLowerCase();

        Currency[] rates = client.getRates(baseCurrency);
        if (rates != null) {
            for (Currency rate : rates) {
                if (rate != null) {
                    System.out.println(rate);
                }
            }
        }

        scanner.close();
    }
}