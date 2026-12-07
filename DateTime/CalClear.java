import java.util.Calendar;
public class CalClear {
  public static void main(String[] args) {
    Calendar cal = Calendar.getInstance();
    IO.println(cal.getTime());
    cal.clear(Calendar.SECOND);
    IO.println(cal.getTime());
    cal.clear();
    IO.println(cal.getTime());
  }
}
