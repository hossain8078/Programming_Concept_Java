import finalproject.Protocol;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Used by the GitHub Actions build.
 *   setup   creates the Songs database and table with two songs
 *   run     sends real commands to the final project server and checks every reply
 *   nodb    checks the server reports an error when there is no database
 */
public class SongServerTest {

    private static int failed = 0;

    public static void main(String[] args) throws Exception {
        if (args[0].equals("setup")) {
            setup();
            return;
        }
        if (args[0].equals("nodb")) {
            check("insert with no database", "#insert|a|b|c|2000|1", "ERROR: Database error, nothing was changed");
            check("lookup with no database", "#select|1", "ERROR: Database error, nothing was changed");
        } else {
            String title = Protocol.encode("Don't Stop | 100% Live");
            check("lookup", "#select|1", "1|First Song|First Artist|First Album|2001|1");
            check("lookup, ID does not exist", "#select|999", "ERROR: Invalid ID");
            check("insert with ' and | and %", "#insert|" + title + "|O'Neil|Best|1999|2", "Song inserted successfully");
            check("lookup the new song", "#select|3", "3|" + title + "|O'Neil|Best|1999|2");
            check("SQL injection stays text", "#update|2|x' WHERE 1=1 --|y|z|2005|3", "Song updated successfully");
            check("other songs did not change", "#select|1", "1|First Song|First Artist|First Album|2001|1");
            check("update, ID does not exist", "#update|999|x|y|z|2005|3", "ERROR: Song not found");
            check("delete", "#delete|3", "Song deleted successfully");
            check("delete again", "#delete|3", "ERROR: Song not found");
        }
        check("empty year", "#insert|a|b|c||1", "ERROR: ID and year must be numbers");
        check("unknown command", "#hello", "ERROR: Unknown command");
        if (failed > 0) {
            System.exit(1);
        }
    }

    private static void check(String name, String command, String expected) throws Exception {
        String reply;
        try (Socket s = new Socket("127.0.0.1", 3202)) {
            s.setSoTimeout(40000);
            ObjectOutputStream out = new ObjectOutputStream(s.getOutputStream());
            out.flush();
            ObjectInputStream in = new ObjectInputStream(s.getInputStream());
            out.writeObject(command);
            out.flush();
            reply = (String) in.readObject();
        }
        if (reply.equals(expected)) {
            System.out.println("OK    " + name);
        } else {
            System.out.println("FAIL  " + name + "\n      expected: " + expected + "\n      got:      " + reply);
            failed++;
        }
    }

    private static void setup() throws Exception {
        String url = "jdbc:sqlserver://localhost:1434;trustServerCertificate=true";
        String user = System.getenv("SONGS_DB_USER");
        String password = System.getenv("SONGS_DB_PASSWORD");
        // SQL Server needs some seconds to start
        for (int i = 1; ; i++) {
            try (Connection c = DriverManager.getConnection(url, user, password); Statement s = c.createStatement()) {
                s.execute("CREATE DATABASE Songs");
                break;
            } catch (SQLException e) {
                if (i == 30) {
                    throw e;
                }
                Thread.sleep(3000);
            }
        }
        try (Connection c = DriverManager.getConnection(url + ";databaseName=Songs", user, password);
                Statement s = c.createStatement()) {
            s.execute("CREATE TABLE Songs (id INT IDENTITY(1,1) PRIMARY KEY, title VARCHAR(100), artist VARCHAR(100), "
                    + "releaseYear INT, genreId INT, album VARCHAR(100))");
            s.execute("INSERT INTO Songs(title, artist, releaseYear, genreId, album) VALUES"
                    + "('First Song', 'First Artist', 2001, 1, 'First Album'),"
                    + "('Second Song', 'Second Artist', 2002, 2, 'Second Album')");
        }
        System.out.println("Songs database is ready");
    }
}
