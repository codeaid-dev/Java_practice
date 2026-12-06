public class Chess extends Game {
  @Override
  void initialize() {
    IO.println("チェス、セットアップ");
  }

  @Override
  void start() {
    IO.println("チェス、スタート");
  }

  @Override
  void end() {
    IO.println("チェックメイト");
  }
}
