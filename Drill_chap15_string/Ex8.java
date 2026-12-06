void main() {
  String eye = IO.readln("目 >>");
  String mouth = IO.readln("口 >>");
  String face = "(^o^)/";
  face = face.replace("^",eye);
  face = face.replace("o",mouth);
  IO.println(face);
}
