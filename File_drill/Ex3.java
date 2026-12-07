import java.io.File;

public class Ex3 {
  public static void main(String[] args) {
    File file = new File("output.txt");
    if (file.exists()) {
      IO.println("ファイルはあります");
      IO.println("ファイルサイズ：" + file.length() + "バイト");
    } else {
      IO.println("ファイルがありません");
    }
  }
}
