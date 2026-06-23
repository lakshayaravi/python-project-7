public class RiskAnalyzer {

    public static void analyze(double amount) {

        System.out.println("\n===== RISK ANALYSIS =====");

        if(amount < 10000) {
            System.out.println("Low Risk Investor");
        }
        else if(amount < 50000) {
            System.out.println("Medium Risk Investor");
        }
        else {
            System.out.println("High Risk Investor");
        }
    }
}