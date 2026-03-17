// pacchetto:
package database;


// pacchetti neccessari:
import java.sql.Connection;
import java.sql.DriverManager;


/**
 * su sql creare la tabella seguente:
 * 
 * CREATE TABLE users (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    username TEXT UNIQUE,
    password TEXT
   );
 * 
 * 
 * 
 */

// classe per la connessione del database:
public class DBConnection {
    private static final String URL = "jdbc:sqlite:users.db";

    public static Connection connect() {
        try {
            return DriverManager.getConnection(URL);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}