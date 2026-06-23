public class Leaderboard {

    public static void showLeader(
            User user) {

        System.out.println(
                "\nTop Investor: "
                + user.getName());

        System.out.println(
                "Balance: ₹"
                + user.getBalance());
    }
}