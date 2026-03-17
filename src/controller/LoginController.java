// pacchetti:
package controller;

// frameworks - librerie
import database.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;


// classe di login di un utente:
public class LoginController {

  // funzione di login: true o false.
  public static boolean login(String username, String password) {
    String sql = "SELECT * FROM users WHERE username=? AND password=?";

    try (Connection conn = DBConnection.connect();
        PreparedStatement stmt = conn.prepareStatement(sql)) {

      stmt.setString(1, username);
      stmt.setString(2, password);

      ResultSet rs = stmt.executeQuery();
      return rs.next();

    } catch (Exception e) {
      return false;
    }
  }
}