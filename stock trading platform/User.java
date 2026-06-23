import java.util.ArrayList;
import java.util.List;

public class User {

    private String name;
    private double balance;

    private Portfolio portfolio;
    private List<Transaction> transactions;
    private Watchlist watchlist;

    public User(String name, double balance) {

        this.name = name;
        this.balance = balance;

        this.portfolio = new Portfolio();
        this.transactions = new ArrayList<>();
        this.watchlist = new Watchlist();
    }

    // Getters
    public String getName() {
        return name;
    }

    public double getBalance() {
        return balance;
    }

    public Portfolio getPortfolio() {
        return portfolio;
    }

    public Watchlist getWatchlist() {
        return watchlist;
    }

    // Buy Stock
    public void buyStock(Stock stock, int quantity) {

        double totalCost = stock.getPrice() * quantity;

        if (balance >= totalCost) {

            balance -= totalCost;

            portfolio.buyStock(stock.getSymbol(), quantity);

            transactions.add(
                new Transaction(
                    stock.getSymbol(),
                    quantity,
                    stock.getPrice(),
                    "BUY"
                )
            );

            Notification.show(
                quantity + " shares of "
                + stock.getSymbol()
                + " purchased successfully!"
            );

        } else {

            Notification.show(
                "Insufficient Balance!"
            );
        }
    }

    // Sell Stock
    public void sellStock(Stock stock, int quantity) {

        if (portfolio.sellStock(
                stock.getSymbol(),
                quantity)) {

            double amount =
                    stock.getPrice() * quantity;

            balance += amount;

            transactions.add(
                new Transaction(
                    stock.getSymbol(),
                    quantity,
                    stock.getPrice(),
                    "SELL"
                )
            );

            Notification.show(
                quantity + " shares of "
                + stock.getSymbol()
                + " sold successfully!"
            );

        } else {

            Notification.show(
                "Not Enough Shares!"
            );
        }
    }

    // Add Stock To Watchlist
    public void addToWatchlist(String symbol) {

        watchlist.addStock(symbol);
    }

    // Display Watchlist
    public void showWatchlist() {

        watchlist.displayWatchlist();
    }

    // Display Transactions
    public void showTransactions() {

        if (transactions.isEmpty()) {

            System.out.println(
                    "No Transactions Found!"
            );

            return;
        }

        System.out.println(
                "\n===== TRANSACTION HISTORY ====="
        );

        for (Transaction t : transactions) {

            System.out.println(t);
        }
    }

    // User Details
    public void displayUserInfo() {

        System.out.println(
                "\n===== USER INFO ====="
        );

        System.out.println(
                "Name : " + name
        );

        System.out.println(
                "Balance : ₹" + balance
        );
    }

    // Portfolio Value
    public void showPortfolioValue(
            Market market) {

        PortfolioReport.showReport(
                portfolio,
                market
        );
    }
}