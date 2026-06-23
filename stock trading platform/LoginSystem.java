import java.util.Scanner;

public class LoginSystem {

    private static final String USERNAME = "admin";
    private static final String PASSWORD = "admin123";

    public static boolean login(Scanner sc) {

        System.out.println("\n===== LOGIN =====");

        System.out.print("Username: ");
        String username = sc.nextLine();

        System.out.print("Password: ");
        String password = sc.nextLine();

        return username.equals(USERNAME)
                && password.equals(PASSWORD);
    }
}