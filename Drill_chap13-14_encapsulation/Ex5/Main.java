public class Main {
  void main() {
    User user = new User("Hoge", "foobarfoobar");
    IO.println("ユーザー名：" + user.getUsername() + " パスワード：" + user.getPassword());
    User error = new User("Foobar", "1234");
  }
}
