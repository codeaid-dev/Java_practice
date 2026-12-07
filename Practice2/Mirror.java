public class Mirror {
  public static void main(String[] args) {
    String str = IO.readln(">>");
    str = str.trim();

    String result = "";
    for(int i = str.length() - 1; i >= 0; i--) {
      if(str.charAt(i) == '>') {
        result += "<";
      } else {
        result += ">";
      }
    }
    IO.println(result);
  }
}
