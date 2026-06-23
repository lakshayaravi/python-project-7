import java.util.ArrayList;

public class Watchlist {

    private ArrayList<String> stocks = new ArrayList<>();

    public void addStock(String symbol) {
        stocks.add(symbol);
        System.out.println(symbol + " added to watchlist.");
    }

    public void displayWatchlist() {

        System.out.println("\n===== WATCHLIST =====");

        if(stocks.isEmpty()) {
            System.out.println("Watchlist Empty!");
            return;
        }

        for(String stock : stocks) {
            System.out.println(stock);
        }
    }
}