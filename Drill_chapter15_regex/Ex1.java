void main() {
  String source = "Hello, World!";
  IO.println(source.matches(".*"));
  IO.println(source.matches(".+"));
  IO.println(source.matches(".{0,}"));
}
