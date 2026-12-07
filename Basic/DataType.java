public class DataType {
  public static void main(String[] args) {
    boolean bool = true;
    IO.println(bool);
    char ch1 = 'A', ch2 = '\u3042';
    IO.println(ch1);
    IO.println(ch2);
    byte by = 127;
    IO.println(by);
//    short sh = 32767;
    short sh = 0x7fff;
//    short sh = 0b0111111111111111;
    IO.println(sh);
    int i = 2147483647;
    IO.println(i);
    long l = 214748364789L;
    IO.println(l);
    float f = 3.14f;
    IO.println(f);
    double d = 3.14159265359;
    IO.println(d);
  }
}
