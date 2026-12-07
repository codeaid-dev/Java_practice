public class LightOff implements Command {
  @Override
  public void execute() {
    IO.println("ライト消灯");
  }
}
