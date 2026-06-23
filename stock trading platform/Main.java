import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Login
        if (!LoginSystem.login(sc)) {
            System.out.println("Invalid Login!");
            sc.close();
            return;
        }

        System.out.println("Login Successful!");

        User user = new User("Investor", 100000);
        Market market = new Market();

        int choice;

        do {

            System.out.println("\n==================================");
            System.out.println("    ADVANCED STOCK TRADING SYSTEM");
            System.out.println("==================================");
            System.out.println("1. View Market");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. View Balance");
            System.out.println("6. Transaction History");
            System.out.println("7. Add Stock to Watchlist");
            System.out.println("8. View Watchlist");
            System.out.println("9. Portfolio Report");
            System.out.println("10. User Information");
            System.out.println("11. Risk Analysis");
            System.out.println("12. Dividend Calculator");
            System.out.println("13. Market News");
            System.out.println("14. AI Trading Bot");
            System.out.println("15. Achievement Check");
            System.out.println("16. Tax Calculator");
            System.out.println("17. Simulate Market Prices");
            System.out.println("0. Exit");

            System.out.print("\nEnter Choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    market.displayMarket();
                    break;

                case 2:
                    System.out.print("Enter Stock Symbol: ");
                    String buySymbol = sc.next();

                    System.out.print("Enter Quantity: ");
                    int buyQty = sc.nextInt();

                    Stock buyStock = market.findStock(buySymbol);

                    if (buyStock != null) {
                        user.buyStock(buyStock, buyQty);
                    } else {
                        System.out.println("Stock Not Found!");
                    }
                    break;

                case 3:
                    System.out.print("Enter Stock Symbol: ");
                    String sellSymbol = sc.next();

                    System.out.print("Enter Quantity: ");
                    int sellQty = sc.nextInt();

                    Stock sellStock = market.findStock(sellSymbol);

                    if (sellStock != null) {
                        user.sellStock(sellStock, sellQty);
                    } else {
                        System.out.println("Stock Not Found!");
                    }
                    break;

                case 4:
                    user.getPortfolio().displayPortfolio();
                    break;

                case 5:
                    System.out.println("Current Balance: ₹" + user.getBalance());
                    break;

                case 6:
                    user.showTransactions();
                    break;

                case 7:
                    System.out.print("Enter Stock Symbol: ");
                    String watchStock = sc.next().toUpperCase();
                    user.addToWatchlist(watchStock);
                    break;

                case 8:
                    user.showWatchlist();
                    break;

                case 9:
                    user.showPortfolioValue(market);
                    break;

                case 10:
                    user.displayUserInfo();
                    break;

                case 11:
                    RiskAnalyzer.analyze(user.getBalance());
                    break;

                case 12:
                    System.out.print("Enter Investment Amount: ₹");
                    double investment = sc.nextDouble();

                    System.out.print("Enter Dividend Rate (%): ");
                    double rate = sc.nextDouble();

                    double dividend =
                            DividendCalculator.calculate(
                                    investment,
                                    rate);

                    System.out.println(
                            "Estimated Dividend: ₹" + dividend);
                    break;

                case 13:
                    MarketNews.displayNews();
                    break;

                case 14:
                    TradingBot.recommend();
                    break;

                case 15:
                    AchievementSystem.check(user);
                    break;

                case 16:
                    System.out.print("Enter Profit Amount: ₹");
                    double profit = sc.nextDouble();

                    double tax =
                            TaxCalculator.calculateTax(profit);

                    System.out.println(
                            "Tax Payable: ₹" + tax);
                    break;

                case 17:

                    System.out.println(
                            "\nSimulating Market Prices...\n");

                    for (Stock stock : market.getStocks()) {

                        PriceSimulator.simulate(stock);

                        stock.displayStock();
                    }
                    break;

                case 0:
                    System.out.println(
                            "\nThank You for Using Stock Trading Platform!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 0);

        sc.close();
    }
}