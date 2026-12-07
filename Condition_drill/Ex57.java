public class Ex57 {
  public static void main(String[] args) {
    String s = IO.readln("入力>>");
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
