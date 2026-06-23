import java.util.Map;

public class PortfolioReport {

    public static void showReport(
            Portfolio portfolio,
            Market market) {

        double total = 0;

        for(Map.Entry<String,Integer> entry :
                portfolio.getHoldings().entrySet()) {

            Stock stock =
                    market.findStock(entry.getKey());

            if(stock != null) {

                total +=
                        stock.getPrice()
                        * entry.getValue();
            }
        }

        System.out.println(
                "\nPortfolio Value: ₹" + total);
    }
}