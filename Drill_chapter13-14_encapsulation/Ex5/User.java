public class User {
  private String username;
  private String password;
  public User(String username, String password) {
    this.username = username;
    if (isValidPassword(password)) {
      this.password = password;
    } else {
      IO.println("パスワードは8文字以上必要です");
    }
  }

  private boolean isValidPassword(String password) {
    return password != null && password.length() >= 8;
  }

  public String getUsername() {
    return username;
  }

  public String getPassword() {
      return password;
  }
}
