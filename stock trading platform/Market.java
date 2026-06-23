import java.util.ArrayList;
import java.util.List;

public class Market {

    private List<Stock> stocks;

    public Market() {

        stocks = new ArrayList<>();

        stocks.add(new Stock("TCS", "Tata Consultancy Services", 3800));
        stocks.add(new Stock("INFY", "Infosys", 1600));
        stocks.add(new Stock("RELI", "Reliance Industries", 2900));
    }

    public void displayMarket() {

        System.out.println("\n===== MARKET DATA =====");

        for (Stock stock : stocks) {
            stock.displayStock();
        }
    }

    public Stock findStock(String symbol) {

        for (Stock stock : stocks) {

            if (stock.getSymbol().equalsIgnoreCase(symbol)) {
                return stock;
            }
        }

        return null;
    }

    // Returns all stocks in the market
    public List<Stock> getStocks() {
        return stocks;
    }
}