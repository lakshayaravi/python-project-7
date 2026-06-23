import java.util.Random;

public class EnhancedPriceSimulator {

    private static Random random = new Random();

    public static void simulate(Stock stock) {

        double current = stock.getPrice();

        double change = (random.nextDouble() * 20) - 10;

        stock.setPrice(current + change);
    }
}