public class AchievementSystem {

    public static void check(User user) {

        System.out.println("\n===== ACHIEVEMENTS =====");

        if (user.getBalance() >= 150000) {

            System.out.println(
                    "🏆 Achievement Unlocked: Wealth Builder");

        } else if (user.getBalance() >= 100000) {

            System.out.println(
                    "🥈 Achievement Unlocked: Smart Investor");

        } else if (user.getBalance() >= 50000) {

            System.out.println(
                    "🥉 Achievement Unlocked: Beginner Trader");

        } else {

            System.out.println(
                    "No achievements unlocked yet.");
        }
    }
}