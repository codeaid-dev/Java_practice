import java.time.LocalDate;
import java.util.Scanner;

public class Ex9 {
  public static void main(String[] args) {
    IO.print("日付1>>");
    String str1 = new Scanner(System.in).nextLine();
    IO.print("日付2>>");
    String str2 = new Scanner(System.in).nextLine();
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
