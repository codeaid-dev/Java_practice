public class Ex5 {
  public static void main(String[] args) {
    String zipcode = IO.readln("郵便番号を入力>>");
    if (zipcode.matches("\\d{3}-\\d{4}")) {
//    if (zipcode.matches("[0-9]{3}-[0-9]{4}")) {
      IO.println("これは郵便番号です");
    } else {
      IO.println("これは郵便番号ではないです");
    }
  }
}
