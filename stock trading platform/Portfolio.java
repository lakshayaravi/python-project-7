import java.util.HashMap;
import java.util.Map;

public class Portfolio {

    private Map<String, Integer> holdings = new HashMap<>();

    public void buyStock(String symbol, int quantity) {
        holdings.put(symbol,
                holdings.getOrDefault(symbol, 0) + quantity);
    }

    public boolean sellStock(String symbol, int quantity) {

        if (!holdings.containsKey(symbol)
                || holdings.get(symbol) < quantity) {
            return false;
        }

        holdings.put(symbol,
                holdings.get(symbol) - quantity);

        if (holdings.get(symbol) == 0) {
            holdings.remove(symbol);
        }

        return true;
    }

    public void displayPortfolio() {

        if (holdings.isEmpty()) {
            System.out.println("Portfolio Empty!");
            return;
        }

        System.out.println("\n===== PORTFOLIO =====");

        for (Map.Entry<String, Integer> entry : holdings.entrySet()) {

            System.out.println(
                    entry.getKey() + " -> " +
                    entry.getValue() + " shares");
        }
    }

    public Map<String, Integer> getHoldings() {
        return holdings;
    }
}