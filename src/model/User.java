// pacchetti:
package model;


// classe Utente
public class User {
  // dati membri
  private String username;
  private String password;

  // costruttore
  public User(String username, String password) {
    this.username = username;
    this.password = password;
  }

  // getter
  public String getUsername() { return username; }
  public String getPassword() { return password; }
}