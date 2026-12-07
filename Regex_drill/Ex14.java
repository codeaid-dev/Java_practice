import java.util.regex.Pattern;
import java.util.regex.Matcher;

public class Ex14 {
  public static void main(String[] args) {
    String input = IO.readln("入力>>");
    String regex = ".*(Java|Python).*";
    Pattern pattern = Pattern.compile(regex, Pattern.CASE_INSENSITIVE);
    Matcher matcher = pattern.matcher(input);
    IO.println(matcher.matches());
  }
}
