import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
public class DateTimeCalc {
  public static void main(String[] args) {
    LocalDateTime local = LocalDateTime.parse("2026-12-24T23:30");
    IO.println(local);
    IO.println(local.plus(1, ChronoUnit.YEARS));
    IO.println(local.plusMonths(3));
    IO.println(local.minusDays(10));
  }
}
