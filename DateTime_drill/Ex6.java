import java.time.LocalDate;
import java.time.Period;

public class Ex6 {
  public static void main(String[] args) {
    String str1 = IO.readln("日付1>>");
    String str2 = IO.readln("日付2>>");
    LocalDate local1 = LocalDate.parse(str1);
    LocalDate local2 = LocalDate.parse(str2);
    Period period = Period.between(local1, local2);
    IO.println("日付の差: " +
              Math.abs(period.getYears()) + "年" +
              Math.abs(period.getMonths()) + "ヶ月" +
              Math.abs(period.getDays()) + "日間");
  }
}
