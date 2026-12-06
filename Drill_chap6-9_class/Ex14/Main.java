public class Main {
  void main() {
    String[] names = {"Pochi", "ハチ", "Jiro", "太郎"};
    DogShelter ds = new DogShelter();
    for (int i = 0; i < names.length; i++) {
      if (ds.addDog(new Dog(names[i]))) {
        IO.println((i+1)+"匹目追加できました");
      } else {
        IO.println("シェルターが満員です");
      }
    }
  }
}
