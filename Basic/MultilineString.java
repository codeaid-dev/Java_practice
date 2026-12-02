public class MultilineString {
  public static void main(String[] args) {
    String str = """
            Hello, World!.
          It's multiline string.
        You don't need to write "\\n".""";
    System.out.println(str);
  }
}
