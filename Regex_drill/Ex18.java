import java.util.regex.Pattern;
import java.util.regex.Matcher;
import java.util.Scanner;

public class Ex18 {
  public static void main(String[] args) {
    IO.print("入力>>");
    String input = new Scanner(System.in).nextLine();
    String regex = "[\\w.-]+\\.[a-zA-Z]{2,}";
    Pattern pattern = Pattern.compile(regex);
    Matcher matcher = pattern.matcher(input);
    IO.println(matcher.matches());
  }
}
