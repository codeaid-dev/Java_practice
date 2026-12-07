import java.time.LocalDate;
public class DateTimeAorB {
  public static void main(String[] args) {
    LocalDate local1 = LocalDate.parse("2025-12-24");
    IO.println(local1);
    LocalDate local2 = local1.plusDays(100);
    IO.println("100日後は"+local2);
    LocalDate now = LocalDate.now();
    if (now.isAfter(local2)) {
      IO.println("本日"+now+"はその日より未来です。");
    } else {
      IO.println("本日"+now+"はその日より過去です。");
    }
  }
}
