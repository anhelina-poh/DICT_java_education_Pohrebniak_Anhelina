package CurrencyExchange;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Scanner;

@SuppressWarnings("all")
public class CurrencyExchange {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        RatesClient client = new RatesClient();
        Map<String, Currency> cache = new HashMap<>();

        System.out.print("> ");
        String baseCurrency = scanner.nextLine().trim().toLowerCase();

        Currency[] initialRates = client.getRates(baseCurrency);
        if (initialRates != null) {
            if (initialRates[0] != null) cache.put("usd", initialRates[0]);
            if (initialRates[1] != null) cache.put("eur", initialRates[1]);
        }

        while (true) {
            System.out.print("> ");
            String targetCurrencyInput = scanner.nextLine().trim().toLowerCase();
            if (targetCurrencyInput.isEmpty()) {
                break;
            }

            System.out.print("> ");
            double amount;
            try {
                amount = Double.parseDouble(scanner.nextLine().trim().replace(',', '.'));
            } catch (NumberFormatException e) {
                System.out.println("Invalid input");
                continue;
            }

            System.out.println("Checking the cache...");
            Currency targetRate = cache.get(targetCurrencyInput);

            if (targetRate != null) {
                System.out.println("It is in the cache!");
            } else {
                System.out.println("Sorry, but it is not in the cache!");
                Currency newRate = client.getRateForCurrency(baseCurrency, targetCurrencyInput);
                if (newRate != null) {
                    cache.put(targetCurrencyInput, newRate);
                    targetRate = newRate;
                } else {
                    System.out.println("Failed to get exchange rate");
                    continue;
                }
            }

            double convertedAmount = client.convertCurrency(amount, targetRate.getRate());
            System.out.printf(Locale.US, "You received %.2f %s.%n", convertedAmount, targetCurrencyInput.toUpperCase());
        }

        scanner.close();
    }
}