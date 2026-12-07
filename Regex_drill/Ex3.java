public class Ex3 {
  public static void main(String[] args) {
    String source = """
    <p>Thank you!</p>
    <p>Good bye</p>""";
    String[] lines = source.split("[\r\n]{1,2}");
    IO.println(java.util.Arrays.toString(lines));
    for (int i=0; i<lines.length; i++) {
//      IO.println(i+1 + "行目：" + lines[i].matches("^<.+>$"));
      IO.println(i+1 + "行目：" + lines[i].matches("<.+>"));
    }
  }
}
