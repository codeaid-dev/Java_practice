public class Soccer extends Game {
  @Override
  void initialize() {
    IO.println("サッカー、セットアップ");
  }

  @Override
  void start() {
    IO.println("キックオフ");
  }

  @Override
  void end() {
    IO.println("タイムアップ");
  }
}
