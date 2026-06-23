import java.io.FileWriter;
import java.io.IOException;
import java.util.Map;

public class FileManager {

    public static void savePortfolio(
            Portfolio portfolio) {

        try {

            FileWriter writer =
                    new FileWriter("portfolio.txt");

            for (Map.Entry<String, Integer> entry :
                    portfolio.getHoldings().entrySet()) {

                writer.write(entry.getKey()
                        + "," +
                        entry.getValue()
                        + "\n");
            }

            writer.close();

            System.out.println(
                    "Portfolio Saved Successfully!");

        } catch (IOException e) {

            System.out.println(
                    "Error Saving Portfolio!");
        }
    }
}