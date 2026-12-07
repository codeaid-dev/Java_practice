import java.util.regex.Pattern;
import java.util.regex.Matcher;

public class Ex13 {
  public static void main(String[] args) {
    String input = IO.readln("入力>>");
    String regex = ".*\\d.*";
//    String regex = "(?=.*[\\d]).*";
    Pattern pattern = Pattern.compile(regex);
    Matcher matcher = pattern.matcher(input);
    IO.println(matcher.matches());
  }
}
