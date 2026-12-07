public class Ex57 {
  public static void main(String[] args) {
    IO.print("入力>>");
    String s = new java.util.Scanner(System.in).nextLine();
    String[] nums = s.split(" ");
    boolean exist = false;
    for (int i=1; i<=10; i++) {
      for (String str : nums) {
        if (str.equals(String.valueOf(i))) {
          exist = true;
        }
      }
      if (!exist) {
        IO.println(i);
        break;
      } else {
        exist = false;
      }
    }    
  }
}
