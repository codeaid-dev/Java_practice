import java.util.Calendar;
public class CalAdd {
  public static void main(String[] args) {
    Calendar cal = Calendar.getInstance();
    IO.println(cal.getTime());
    cal.add(Calendar.YEAR, 3);
    IO.println(cal.getTime());
    cal.add(Calendar.YEAR, -5);
    IO.println(cal.getTime());
  }
}
