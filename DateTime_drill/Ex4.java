import java.util.Calendar;

public class Ex4 {
  public static void main(String[] args) {
    int year = Integer.parseInt(IO.readln("年を入力してください: "));
    // 1月=1, 2月=2...
    int month = Integer.parseInt(IO.readln("月を入力してください: "));
    int day = Integer.parseInt(IO.readln("日を入力してください: "));
    Calendar calendar = Calendar.getInstance();
    calendar.set(year, month - 1, day); // 月は0から始まる
    calendar.add(Calendar.DAY_OF_MONTH, 1);

    IO.println("翌日: " + calendar.get(Calendar.YEAR) + "年" +
            (calendar.get(Calendar.MONTH) + 1) + "月" +
            calendar.get(Calendar.DAY_OF_MONTH) + "日");
  }
}
