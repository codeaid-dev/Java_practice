import java.time.LocalDate;

public class Ex9 {
  public static void main(String[] args) {
    String str1 = IO.readln("日付1>>");
    String str2 = IO.readln("日付2>>");
    LocalDate local1 = LocalDate.parse(str1);
    LocalDate local2 = LocalDate.parse(str2);
    if (local1.isBefore(local2)) {
      IO.println("日付1["+str1+"]は、日付2["+str2+"]より古いです");
    } else if (local1.isAfter(local2)) {
      IO.println("日付1["+str1+"]は、日付2["+str2+"]より新しいです");
    } else {
      IO.println("日付1と日付2は同じ日付です");
    }
  }
}
