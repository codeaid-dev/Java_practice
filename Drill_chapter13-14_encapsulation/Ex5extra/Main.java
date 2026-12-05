public class Main {
  void main() {
    User user = User.getInstance("Hoge", "foobarfoobar");
    IO.println("ユーザー名：" + user.getUsername() + " パスワード：" + user.getPassword());
    User user2 = User.getInstance("Foobar", "1234");
    if (user2 == null)
      IO.println("userがnullです");
  }
}
