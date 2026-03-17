// pacchetti:
package controller;

// frameworks - librerie:
import database.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;


// classe per registrazione di un Utente:
public class RegisterController {

  // funzione di registrazione: true o false.
  public static boolean register(String username, String password) {
    String sql = "INSERT INTO users(username, password) VALUES(?, ?)";

    try (Connection conn = DBConnection.connect();
      PreparedStatement stmt = conn.prepareStatement(sql)) {

      stmt.setString(1, username);
      stmt.setString(2, password);
      stmt.executeUpdate();
      return true;

    } catch (Exception e) {
      System.out.println("Errore registrazione");
      return false;
    }
  }
}