public class Ex18 {
  public static void main(String[] args) {
    IO.print("目 >>");
    String eye = new java.util.).nextLine();
    IO.print("口 >>");
    String mouth = new java.util.).nextLine();
    String face = "(^o^)/";
    face = face.replace("^",eye);
    face = face.replace("o",mouth);
    IO.println(face);
  }
}
