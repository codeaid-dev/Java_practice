import java.util.regex.Pattern;
import java.util.regex.Matcher;

public class Ex15 {
  public static void main(String[] args) {
    String input = IO.readln("入力>>");
    String regex = "\\d{1,3}(\\.\\d{1,3}){3}";
    Pattern pattern = Pattern.compile(regex);
    Matcher matcher = pattern.matcher(input);
    IO.println(matcher.matches());
  }
}
