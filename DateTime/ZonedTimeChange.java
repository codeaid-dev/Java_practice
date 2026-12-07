import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

public class ZonedTimeChange {
  public static void main(String[] args) {
    DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy年MM月dd日 HH時mm分ss秒");
    ZonedDateTime tokyo = ZonedDateTime.now(ZoneId.of("Asia/Tokyo"));
    ZonedDateTime newyork = tokyo.withZoneSameInstant(ZoneId.of("America/New_York"));
    String s1 = tokyo.format(dtf);
    String s2 = newyork.format(dtf);
    IO.println(tokyo);
    IO.println(newyork);
    IO.println(s1);
    IO.println(s2);
  }
}
