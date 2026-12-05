public class Main {
  void main() {
    Book book = new Book("Java入門", 3200);
    IO.println("タイトル：" + book.getTitle());
    IO.println("価格：" + book.getPrice() + "円");
    book.setTitle("Java入門(応用編)");
    IO.println("タイトル：" + book.getTitle());
  }
}
