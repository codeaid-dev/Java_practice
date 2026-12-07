public class ForeachSample {
  public static void main(String[] args) {
    String[] langs = {"Java","Python","C#"};
    for (String val : langs) {
      IO.print(val + "/");
    }
    IO.println("");
  }
}
