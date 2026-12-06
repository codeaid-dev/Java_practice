public class LightOn implements Command {
  @Override
  public void execute() {
    IO.println("ライト点灯");
  }
}
