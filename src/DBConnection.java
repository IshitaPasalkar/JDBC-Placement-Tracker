import java.sql.Connection;
import java.sql.DriverManager;
import io.github.cdimascio.dotenv.Dotenv;

public class DBConnection {

    private static final Dotenv dotenv =
            Dotenv.configure()
                    .ignoreIfMissing()
                    .load();

    private static final String URL =
            dotenv.get("DB_URL");

    private static final String USER =
            dotenv.get("DB_USER");

    private static final String PASSWORD =
            dotenv.get("DB_PASSWORD");

    public static Connection getConnection() {

        try {

            return DriverManager.getConnection(URL, USER, PASSWORD);

        }
        catch (Exception e) {

            System.out.println("Connection Failed");
            e.printStackTrace();

            return null;
        }
    }
}
