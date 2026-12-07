import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class HashSample {
  private static final String SALT = "E2k6h:Z5xp%@0?PEongh@:@mkHc>wS;G";
  public static void main(String[] args) {
    String s1 = IO.readln("データ1：");
    String s2 = IO.readln("データ2：");

    String res1 = hash(s1+SALT);
    IO.println(res1);
    String res2 = hash(s2+SALT);
    IO.println(res2);
    if (res1.equals(res2)) {
      IO.println("2つのデータは同じ");
    } else {
      IO.println("2つのデータは違う");
    }
  }
  private static String hash(String text) {
    String res = null;
    try {
      MessageDigest md = MessageDigest.getInstance("SHA-256");
      md.update(text.getBytes());
      byte[] digest = md.digest();
      res = new String(digest, "UTF-8");
    } catch(NoSuchAlgorithmException e) {
      IO.println(e.getLocalizedMessage());
    } catch(UnsupportedEncodingException e) {
      IO.println(e.getLocalizedMessage());
    }
    return res;
  }
}
