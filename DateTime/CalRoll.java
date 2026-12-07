import java.util.Calendar;
public class CalRoll {
  public static void main(String[] args) {
    Calendar cal = Calendar.getInstance();
    IO.println(cal.getTime());
    cal.roll(Calendar.MINUTE, true);
    IO.println(cal.getTime());
    cal.roll(Calendar.MINUTE, 50);
    IO.println(cal.getTime());
  }
}
