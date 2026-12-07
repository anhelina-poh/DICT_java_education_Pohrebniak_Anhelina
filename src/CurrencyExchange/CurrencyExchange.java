package CurrencyExchange;

import java.util.Locale;
import java.util.Scanner;

@SuppressWarnings("all")
public class CurrencyExchange {
    static void main() {
        Scanner scanner = new Scanner(System.in);

        Currency[] currencies = {
                new Currency("ARS", "Argentine Peso", 0.82, "N/A"),
                new Currency("HNL", "Honduran Lempira", 0.17, "N/A"),
                new Currency("AUD", "Australian Dollar", 1.9622, "N/A"),
                new Currency("MAD", "Moroccan Dirham", 0.208, "N/A")
        };

        System.out.print("> ");
        String input = scanner.nextLine().trim();
        double coins = Double.parseDouble(input.replace(',', '.'));

        for (Currency currency : currencies) {
            double converted = Math.round(coins * currency.getRate() * 100.0) / 100.0;
            String formattedValue = (converted % 1 == 0)
                    ? String.format(Locale.US, "%.0f", converted)
                    : String.format(Locale.US, "%.2f", converted).replaceAll("0$", "");
            System.out.println("I will get " + formattedValue + " " + currency.getCode() +
                    " from the sale of " + input + " mycoins.");
        }

        scanner.close();
    }
}