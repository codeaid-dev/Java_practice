public class Ex8 {
  public static void main(String[] args) {
    int count = 0;
    //int total = count++;
    int total = ++count;
    IO.println("ひつじが"+count+"匹");
    //total = count++;
    total = ++count;
    IO.println("ひつじが"+count+"匹");
    //total = count++;
    total = ++count;
    IO.println("ひつじが"+count+"匹");
    IO.println("全部で"+total+"匹");
  }
}
