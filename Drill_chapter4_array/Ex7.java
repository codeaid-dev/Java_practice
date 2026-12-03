void main() {
  String[] names = {"Ken", "Naoko", "Masaki", "Tom", "Kazue"};

  for (String name : names) {
    if (name.length() >= 5) {
      IO.println(name);
    }
  }
}
