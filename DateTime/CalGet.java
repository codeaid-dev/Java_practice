import java.util.Calendar;
public class CalGet {
  public static void main(String[] args) {
    Calendar cal = Calendar.getInstance();
    IO.println(cal.get(Calendar.YEAR));
    IO.println(cal.get(Calendar.MONTH)+1);
    IO.println(cal.get(Calendar.DATE));
  }
}
