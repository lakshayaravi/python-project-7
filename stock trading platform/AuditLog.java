import java.io.FileWriter;

public class AuditLog {

    public static void log(String activity) {

        try {

            FileWriter fw =
                new FileWriter(
                    "auditlog.txt",
                    true);

            fw.write(activity + "\n");

            fw.close();

        } catch(Exception e) {

            System.out.println(
                "Unable to save log.");
        }
    }
}